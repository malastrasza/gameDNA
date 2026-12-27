package neqrofukk.gamedna.dto.game;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record GameResponse(
        @Schema(description = "Game id", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        Long id,

        @Schema(description = "Game title", example = "The Witcher 3: Wild Hunt", requiredMode = Schema.RequiredMode.REQUIRED)
        String title,

        @Schema(description = "Optional rating, up to two decimal places", example = "9.89")
        BigDecimal rating,

        @Schema(description = "Game description", example = "2015 open-world action role-playing game developed by CD Projekt Red.")
        String description
) {
}
