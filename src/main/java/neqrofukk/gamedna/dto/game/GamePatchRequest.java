package neqrofukk.gamedna.dto.game;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record GamePatchRequest(
//        @Pattern() TODO
        @Size(max = 255)
        String title,
        @DecimalMin("0.00")
        @DecimalMax("10.00")
        @Digits(integer = 2, fraction = 2)
        @Nullable
        BigDecimal rating,
        @Size(max = 5000)
        @Nullable
        String description
) {
}
