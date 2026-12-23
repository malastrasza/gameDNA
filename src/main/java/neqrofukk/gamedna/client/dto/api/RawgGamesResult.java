package neqrofukk.gamedna.client.dto.api;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.util.List;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record RawgGamesResult(
        Integer id,
        String slug,
        String name,
        String released, // TODO potentially can be LocalDateTime
        Boolean tba,
        String backgroundImage,
        Double rating,
        Integer ratingTop,
        JsonNode ratings, // TODO check what does the API return
        Integer ratingsCount,
        String reviewsTextCount,
        Integer added,
        JsonNode addedByStatus, // TODO same as above
        Integer metacritic,
        Integer playtime,
        Integer suggestionsCount,
        String updated,
        RawgGamesEsrbRating esrbRating,
        List<RawgGamesPlatforms> platforms
) {
}
