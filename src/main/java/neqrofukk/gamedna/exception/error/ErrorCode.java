package neqrofukk.gamedna.exception.error;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // GameDNA
    /* 404 Not Found */ GAME_NOT_FOUND(HttpStatus.NOT_FOUND, "Game not found"),

    // RawgAPI
    /* 502 Bad Gateway */ RAWG_UNAUTHORIZED(HttpStatus.BAD_GATEWAY, "Rawg API connection is unauthorized"), // Unauthorized for RAWG is essentialy also bad gateway for the client, since unauthorized info is only for developer
    /* 502 Bad Gateway */ RAWG_BAD_GATEWAY(HttpStatus.BAD_GATEWAY, "Rawg API bad gateway"),
    /* 503 Unavailable */ RAWG_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "Rawg API service unavailable"),
    /* 504 Timeout */ RAWG_GATEWAY_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, "Rawg API gateway timeout"),

    // Other/General
    /* 400 Invalid Request */ INVALID_REQUEST(HttpStatus.BAD_REQUEST, "Invalid request"),
    /* 404 Not Found */ RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "Resource not found"),
    /* 405 Method Not Allowed */ METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "Method not allowed"),
    /* 406 Not Acceptable */ NOT_ACCEPTABLE(HttpStatus.NOT_ACCEPTABLE, "Format not acceptable"),
    /* 415 Unsupported Media Type */ UNSUPPORTED_MEDIA_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Unsupported media type"),
    /* 500 Internal Server Error */ INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error");

    private final HttpStatus status;
    private final String title;

    public String code() { return name(); }

}
