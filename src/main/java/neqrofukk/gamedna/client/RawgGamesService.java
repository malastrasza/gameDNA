package neqrofukk.gamedna.client;

import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.dto.api.RawgGamesResponse;
import neqrofukk.gamedna.config.RawgProperties;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgBadGatewayException;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgUnauthorizedException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;

@Service
@RequiredArgsConstructor
public class RawgGamesService {

    private final RawgGamesAPIClient client;
    private final RawgProperties properties;

    public RawgGamesResponse getGames() {
        try {
            return client.getGames(properties.key());
        } catch (RestClientResponseException e) {
            throw mapRawgResponseError(e);
        }
    }

    private RuntimeException mapRawgResponseError(RestClientResponseException e) {
        int status = e.getStatusCode().value();

        return switch (status) {
            case 401 -> new RawgUnauthorizedException(e);
            default -> new RawgBadGatewayException(e);
        };

    }
}
