package neqrofukk.gamedna.service;

import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.RawgGamesAPIClient;
import neqrofukk.gamedna.client.RawgGamesService;
import neqrofukk.gamedna.client.dto.RawgGamesResponse;
import neqrofukk.gamedna.config.RawgProperties;
import neqrofukk.gamedna.dto.GameDto;
import org.springframework.stereotype.Service;

import java.util.List;

//import neqrofukk.gamedna.entity.Game;
//import neqrofukk.gamedna.repository.GameRepository;

@Service
@RequiredArgsConstructor
public class GameService {

    private final RawgGamesService rawgGamesAPIService;
//    private GameRepository repository;

    public List<String> getAllGames() {

        throw new IllegalStateException("boom");

//        return List.of("game1", "game2");
    }

    public RawgGamesResponse getAllRawgGames() {
        return rawgGamesAPIService.getGames();
    }

    public GameDto getGameById(Long id) { // TODO Add GameResponseDto so it's differentiated
//        Optional<Game> game = repository.findById(id); // TODO Add exception so it's not assigned to Optional
        return new GameDto("1", 2.0, "3"); // TODO
    }
}
