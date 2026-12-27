package neqrofukk.gamedna.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.dto.app.RawgGamesResponseSummary;
import neqrofukk.gamedna.controller.openapi.GameControllerInterface;
import neqrofukk.gamedna.dto.game.GameCreateRequest;
import neqrofukk.gamedna.dto.game.GamePatchRequest;
import neqrofukk.gamedna.dto.game.GameResponse;
import neqrofukk.gamedna.dto.game.GameUpdateRequest;
import neqrofukk.gamedna.dto.general.PageResponse;
import neqrofukk.gamedna.service.GameService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/games")
@RequiredArgsConstructor
public class GameController implements GameControllerInterface {
    private final GameService service;

    // GameDNA: GET all games
    @Override
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public PageResponse<GameResponse> getAllGames(@PageableDefault(sort = { "title", "id" }, size = 20) Pageable pageable) {
        return service.getAllGames(pageable);
    }

    // GameDNA: GET single game
    @Override
    @GetMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public GameResponse getGameById(@PathVariable @Min(1) Long id) {
        return service.getGameById(id);
    }

    // GameDNA: POST (create) single game
    @Override
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<GameResponse> createGame(@Valid @RequestBody GameCreateRequest game) {
        GameResponse response = service.createGame(game);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(location).body(response);
    }

    // GameDNA: PUT (update) single game
    @Override
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public GameResponse updateGame(@PathVariable @Min(1) Long id, @Valid @RequestBody GameUpdateRequest game) {
        return service.updateGame(id, game);
    }

    // GameDNA: PATCH (partially update) single game
    @Override
    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public GameResponse patchGame(@PathVariable @Min(1) Long id, @Valid @RequestBody GamePatchRequest game) {
        return service.patchGame(id, game);
    }

    // GameDNA: DELETE single game
    @Override
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable @Min(1) Long id) {
        service.deleteGame(id);
    }

    // RawgAPI: GET all games
    @Override
    @GetMapping(value = "/rawg")
    @ResponseStatus(HttpStatus.OK)
    public RawgGamesResponseSummary getAllRawgGames() {
        return service.getAllRawgGames();
    }

}
