package neqrofukk.gamedna.dto.game;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record GamePatchRequest(
        @Schema(description = "Game title", example = "The Witcher 3: Wild Hunt")
        @Pattern(regexp = "(?s).*\\S.*", message = "must not be blank") // @NotBlank wouldn't pass null, while regexp allows null, but doesn't pass empty strings. Null in patch means "do not change"
        @Size(max = 255)
        String title,

        @Schema(description = "Optional rating, up to two decimal places", example = "9.89")
        @DecimalMin("0.00")
        @DecimalMax("10.00")
        @Digits(integer = 2, fraction = 2)
        @Nullable
        BigDecimal rating,

        @Schema(description = "Game description", example = "2015 open-world action role-playing game developed by CD Projekt Red.")
        @Size(max = 5000)
        @Nullable
        String description
) {
}
