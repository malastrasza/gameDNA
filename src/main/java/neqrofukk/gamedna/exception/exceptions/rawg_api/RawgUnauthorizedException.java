package neqrofukk.gamedna.exception.exceptions.rawg_api;

import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;

public class RawgUnauthorizedException extends GameDnaException {

    public RawgUnauthorizedException(Throwable cause) {
        super(ErrorCode.RAWG_UNAUTHORIZED, "Rawg API connection is unauthorized", cause);
    }

}
