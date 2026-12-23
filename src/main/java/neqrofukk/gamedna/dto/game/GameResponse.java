package neqrofukk.gamedna.dto.game;

import java.math.BigDecimal;

public record GameResponse(
        Long id,
        String title,
        BigDecimal rating,
        String description
) {
}
