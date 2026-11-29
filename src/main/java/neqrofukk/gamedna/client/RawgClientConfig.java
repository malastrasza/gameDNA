package neqrofukk.gamedna.client;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(group = "rawg", types = RawgGamesAPIClient.class)
public class RawgClientConfig {
}
