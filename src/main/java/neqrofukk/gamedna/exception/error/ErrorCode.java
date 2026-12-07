package neqrofukk.gamedna.exception.error;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // GameDNA
    GAME_NOT_FOUND(HttpStatus.NOT_FOUND, "Game not found"), // TODO Add everywhere comments with status code

    // RawgAPI
    /* 401 Unauthorized */ RAWG_UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "Rawg API connection is unathorized"),
    /* 502 Bad Gateway */ RAWG_BAD_GATEWAY(HttpStatus.BAD_GATEWAY, "Rawg API bad gateway"),
    /* 503 Unavailable */ RAWG_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "Rawg API service unavailable"),

    // Other
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error"),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "Resource not found");

    private final HttpStatus status;
    private final String title;

    public String code() { return name(); }

}
