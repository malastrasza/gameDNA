package neqrofukk.gamedna.client.dto.app;

import java.util.List;

public record RawgGamesResponseSummary(
        Integer count,
        Boolean hasNext,
        List<RawgGamesResultSummary> games
) { }
