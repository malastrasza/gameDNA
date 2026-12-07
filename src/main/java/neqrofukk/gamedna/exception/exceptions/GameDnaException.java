package neqrofukk.gamedna.exception.exceptions;

import lombok.Getter;
import neqrofukk.gamedna.exception.error.ErrorCode;

@Getter
public abstract class GameDnaException extends RuntimeException {

    private final ErrorCode errorCode;

    protected GameDnaException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    protected GameDnaException(ErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

}
