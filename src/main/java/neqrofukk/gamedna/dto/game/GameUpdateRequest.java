package neqrofukk.gamedna.dto.game;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record GameUpdateRequest(
        @Schema(description = "Game title", example = "The Witcher 3: Wild Hunt")
        @NotBlank
        @Size(max = 255)
        String title,

        @Schema(description = "Optional rating, up to two decimal places", example = "9.89")
        @DecimalMin("0.00")
        @DecimalMax("10.00")
        @Digits(integer = 2, fraction = 2)
        BigDecimal rating,

        @Schema(description = "Game description", example = "2015 open-world action role-playing game developed by CD Projekt Red.")
        @Size(max = 5000)
        String description
) {
}
