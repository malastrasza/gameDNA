package neqrofukk.gamedna.client.dto.app;

import java.util.List;

public record RawgGamesResultSummary(
        Integer id,
        String name,
        String released, // TODO potentially can be LocalDateTime
        Boolean tba,
        String backgroundImage,
        Double rating,
        Integer metacritic,
        List<String> platforms
) {
}
