package neqrofukk.gamedna.client;

import neqrofukk.gamedna.client.dto.api.RawgGamesResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange(accept = "application/json")
public interface RawgGamesAPIClient {

    @GetExchange("/games")
    RawgGamesResponse getGames(@RequestParam("key") String key);

}
