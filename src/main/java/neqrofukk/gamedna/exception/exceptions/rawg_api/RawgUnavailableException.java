package neqrofukk.gamedna.exception.exceptions.rawg_api;

import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;

public class RawgUnavailableException extends GameDnaException {

    public RawgUnavailableException(Throwable cause) {
        super(ErrorCode.RAWG_UNAVAILABLE, "RawgAPI is unavailable", cause);
    }

}
