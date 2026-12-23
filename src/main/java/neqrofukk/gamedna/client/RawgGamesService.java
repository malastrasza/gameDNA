package neqrofukk.gamedna.client;

import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.dto.app.RawgGamesResponseSummary;
import neqrofukk.gamedna.config.RawgProperties;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgBadGatewayException;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgGatewayTimeoutException;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgUnauthorizedException;
import neqrofukk.gamedna.exception.exceptions.rawg_api.RawgUnavailableException;
import neqrofukk.gamedna.mapper.RawgGamesMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;

import java.net.SocketTimeoutException;
import java.net.http.HttpTimeoutException;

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
        } catch (ResourceAccessException e) {
            throw mapRawgAccessError(e);
        }
    }

    private RuntimeException mapRawgResponseError(RestClientResponseException e) {
        int status = e.getStatusCode().value();
        return switch (status) {
            case 401 -> new RawgUnauthorizedException(e);
            case 503 -> new RawgUnavailableException(e);
            default -> new RawgBadGatewayException(e);
        };
    }

    private RuntimeException mapRawgAccessError(ResourceAccessException e) {
        if (e.getCause() instanceof HttpTimeoutException || e.getCause() instanceof SocketTimeoutException) {
            return new RawgGatewayTimeoutException(e);
        }
        return new RawgUnavailableException(e);
    }
}
