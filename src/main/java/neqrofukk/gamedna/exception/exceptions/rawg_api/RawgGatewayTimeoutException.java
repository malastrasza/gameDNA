package neqrofukk.gamedna.exception.exceptions.rawg_api;

import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;

public class RawgGatewayTimeoutException extends GameDnaException {

    public RawgGatewayTimeoutException(Throwable cause) {
        super(ErrorCode.RAWG_GATEWAY_TIMEOUT, "Rawg API Gateway Timeout", cause);
    }

}
