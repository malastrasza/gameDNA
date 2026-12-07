package neqrofukk.gamedna.exception.handler;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@Slf4j
@RestControllerAdvice
public class GameDnaHandler extends ResponseEntityExceptionHandler {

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

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception e, HttpServletRequest request) {
        log.error("{} failed unexpectedly", describe(request), e);

        ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
        ProblemDetail p = ProblemDetail.forStatusAndDetail(errorCode.getStatus(), "Unknown error");
        p.setTitle(errorCode.getTitle());
        p.setProperty("code", errorCode.code());
        return p;
    }

    private String describe(HttpServletRequest request) {
        return request.getMethod() + " " + request.getRequestURI();
    }
}
