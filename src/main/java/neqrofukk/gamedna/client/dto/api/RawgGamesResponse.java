package neqrofukk.gamedna.client.dto.api;

import java.util.List;

public record RawgGamesResponse(
        Integer count,
        String next,
        String previous,
        List<RawgGamesResult> results
) { }
