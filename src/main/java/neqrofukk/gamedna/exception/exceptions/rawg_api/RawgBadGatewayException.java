package neqrofukk.gamedna.exception.exceptions.rawg_api;

import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;

public class RawgBadGatewayException extends GameDnaException {

    public RawgBadGatewayException(Throwable cause) {
        super(ErrorCode.RAWG_BAD_GATEWAY, "Rawg API Bad Gateway", cause);
    }

}
