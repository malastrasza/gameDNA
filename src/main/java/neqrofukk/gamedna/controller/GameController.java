package neqrofukk.gamedna.controller;

import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.dto.RawgGamesResponse;
import neqrofukk.gamedna.service.GameService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService service;

    @GetMapping(value = "/all")
    public List<String> getAllGames() {
        return service.getAllGames();
    }

    @GetMapping(value = "all/rawg")
    public RawgGamesResponse getAllRawgGames() { return service.getAllRawgGames(); }
}
