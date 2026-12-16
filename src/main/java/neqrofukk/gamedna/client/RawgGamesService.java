package neqrofukk.gamedna.client;

import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.dto.app.RawgGamesResponseSummary;
import neqrofukk.gamedna.config.RawgProperties;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgBadGatewayException;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgUnauthorizedException;
import neqrofukk.gamedna.mapper.RawgGamesMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;

@Service
@RequiredArgsConstructor
public class RawgGamesService {

    private final RawgGamesAPIClient client;
    private final RawgProperties properties;
    private final RawgGamesMapper mapper;

    public RawgGamesResponseSummary getGames() {
        try {
            return mapper.toResponseSummary(client.getGames(properties.key()));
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
