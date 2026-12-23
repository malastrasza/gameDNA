package neqrofukk.gamedna.exception.exceptions.gamedna;

import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;

public class InvalidRequestException extends GameDnaException {

    public InvalidRequestException(String message) {
        super(ErrorCode.INVALID_REQUEST, message);
    }

}
