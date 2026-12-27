package neqrofukk.gamedna.client.dto.app;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

public record RawgGamesResultSummary(
        Integer id,
        String name,
        String released, // TODO potentially can be LocalDateTime
        Boolean tba,
        String backgroundImage,
        @Schema(description = "RawgAPI has scale 0-5, while GameDNA app has 0-10", example = "3.69")
        Double rating,
        Integer metacritic,
        List<String> platforms
) {
}
