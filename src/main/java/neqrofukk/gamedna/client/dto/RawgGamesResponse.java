package neqrofukk.gamedna.client.dto;

import java.util.List;

public record RawgGamesResponse(
        Integer count,
        String next,
        String previous,
        List<RawgGamesResult> results
) { }
