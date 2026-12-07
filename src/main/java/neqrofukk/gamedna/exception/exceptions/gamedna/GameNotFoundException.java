package neqrofukk.gamedna.exception.exceptions.gamedna;

import neqrofukk.gamedna.exception.error.ErrorCode;
import neqrofukk.gamedna.exception.exceptions.GameDnaException;

public class GameNotFoundException extends GameDnaException {

    public GameNotFoundException(Long id) {
        super(ErrorCode.GAME_NOT_FOUND, "Game with id: " + id + " was not found");
    }

}
