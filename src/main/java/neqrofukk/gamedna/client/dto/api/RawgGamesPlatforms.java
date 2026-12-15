package neqrofukk.gamedna.client.dto.api;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record RawgGamesPlatforms(
        RawgGamesPlatform platform,
        String releasedAt, // potentially can be LocalDate
        RawgGamesRequirements requirements
) {
}
