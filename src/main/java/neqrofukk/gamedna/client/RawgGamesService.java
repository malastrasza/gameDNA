package neqrofukk.gamedna.client;

import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.dto.RawgGamesResponse;
import neqrofukk.gamedna.config.RawgProperties;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RawgGamesService {

    private final RawgGamesAPIClient client;
    private final RawgProperties properties;

    public RawgGamesResponse getGames() {
        return client.getGames(properties.key());
    }
}
