package neqrofukk.gamedna.controller.openapi;

import java.util.List;

public record GameApiError(
        String type,
        String title,
        int status,
        String detail,
        String instance,
        String code,
        List<FieldError> errors
) {
    public record FieldError(String field, String message) {}
}
