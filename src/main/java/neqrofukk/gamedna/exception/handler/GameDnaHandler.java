package neqrofukk.gamedna.exception.handler;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.http.*;
import org.springframework.validation.method.ParameterErrors;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GameDnaHandler extends ResponseEntityExceptionHandler {

    // Handler for all my GameDNA related exceptions (which inherit GameDnaException)
    @ExceptionHandler(GameDnaException.class)
    public ProblemDetail handleGameDna(GameDnaException e, HttpServletRequest request) {
        ErrorCode errorCode = e.getErrorCode();
        HttpStatus status = errorCode.getStatus();

        if (status.is5xxServerError()) {
            log.error("{} failed with code {}", describe(request), errorCode.code(), e);
        } else {
            log.warn("{} rejected with code {}", describe(request), errorCode.code());
        }

        ProblemDetail p = ProblemDetail.forStatusAndDetail(status, e.getMessage());
        p.setTitle(errorCode.getTitle());
        p.setProperty("code", errorCode.code());
        return p;
    }

    // Handler for everything else that was unhandled (500, fallbacks) - everything inherits from Exception, so if exception isn't handled by any other handler, it ends up here
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception e, HttpServletRequest request) {
        log.error("{} failed unexpectedly", describe(request), e);

        ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
        ProblemDetail p = ProblemDetail.forStatusAndDetail(errorCode.getStatus(), "Unknown error");
        p.setTitle(errorCode.getTitle());
        p.setProperty("code", errorCode.code());
        return p;
    }

    // Handler for expections that stem from @Valid validations (like in Controller parameter or in Dto validations of body - @RequestBody)
    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, @NonNull HttpHeaders headers, @NonNull HttpStatusCode status, @NonNull WebRequest request) {

        ProblemDetail p = ProblemDetail.forStatusAndDetail(status, "Validation failed");

        List<Map<String, String>> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(e -> Map.of("field", e.getField(), "message", String.valueOf(e.getDefaultMessage())))
                .toList();

        p.setProperty("errors", errors);

        return handleExceptionInternal(ex, p, headers, status, request);
    }

    // Handler for exceptions that stem from @Valid annotations at parameters - @PathVariable, @RequestParam (if there's both validation of parameter and body this one also takes over)
    @Override
    protected @Nullable ResponseEntity<Object> handleHandlerMethodValidationException(@NonNull HandlerMethodValidationException ex, @NonNull HttpHeaders headers, @NonNull HttpStatusCode status, @NonNull WebRequest request) {

        ProblemDetail p = ProblemDetail.forStatusAndDetail(status, "Validation failed");

        List<Map<String, String>> errors = new ArrayList<>();

        for (ParameterValidationResult result : ex.getParameterValidationResults()) {
            if (result instanceof ParameterErrors parameterErrors) {
                // @Valid object (e.g. @RequestBody): errors are per field
                parameterErrors.getFieldErrors().forEach(fe ->
                        errors.add(Map.of("field", fe.getField(), "message", String.valueOf(fe.getDefaultMessage()))));
            } else {
                // plain parameter (e.g. @PathVariable @Min(1) id): there is no field, so use the parameter name
                String name = String.valueOf(result.getMethodParameter().getParameterName());
                result.getResolvableErrors().forEach(re ->
                        errors.add(Map.of("field", name, "message", String.valueOf(re.getDefaultMessage()))));
            }
        }

        p.setProperty("errors", errors);

        return handleExceptionInternal(ex, p, headers, status, request);
    }

    @Override
    // Overriding default exception handling exceptions from ResponseEntityExceptionHandler (this class extends it), for more specific info - this is the method that other handlers call, so it just adds new fields for more robust log
    protected @Nullable ResponseEntity<Object> handleExceptionInternal(
            @NonNull Exception e, @Nullable Object body, @NonNull HttpHeaders headers, @NonNull HttpStatusCode statusCode, @NonNull WebRequest request) {
        ResponseEntity<Object> response = super.handleExceptionInternal(e, body, headers, statusCode, request);
        ErrorCode errorCode = resolveErrorCode(statusCode);

        String code = errorCode != null ? errorCode.code() : HttpStatusCode.valueOf(statusCode.value()).toString();

        if (statusCode.is5xxServerError()) {
            log.error("{} failed with code {}", request.getDescription(false), code, e);
        } else {
            log.warn("{} rejected with code {}", request.getDescription(false), code);
        }

        if (errorCode != null && response != null && response.getBody() instanceof ProblemDetail problem) {
            problem.setTitle(errorCode.getTitle());
            problem.setProperty("code", errorCode.code());
        }

        return response;
    }

    private @Nullable ErrorCode resolveErrorCode(HttpStatusCode status) {
        return switch (status.value()) {
            case 400 -> ErrorCode.INVALID_REQUEST;
            case 404 -> ErrorCode.RESOURCE_NOT_FOUND;
            case 405 -> ErrorCode.METHOD_NOT_ALLOWED;
            case 406 -> ErrorCode.NOT_ACCEPTABLE;
            case 415 -> ErrorCode.UNSUPPORTED_MEDIA_TYPE;
            case 500 -> ErrorCode.INTERNAL_ERROR;
            default -> null;
        };
    }

    private String describe(HttpServletRequest request) {
        return request.getMethod() + " " + request.getRequestURI();
    }
}
