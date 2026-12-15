package neqrofukk.gamedna.mapper;

import neqrofukk.gamedna.client.dto.api.RawgGamesResponse;
import neqrofukk.gamedna.client.dto.api.RawgGamesResult;
import neqrofukk.gamedna.client.dto.app.RawgGamesResponseSummary;
import neqrofukk.gamedna.client.dto.app.RawgGamesResultSummary;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface RawgGamesMapper {

    RawgGamesResponseSummary toResponseSummary(RawgGamesResponse rawgGameApi);

    RawgGamesResultSummary toResultSummary(RawgGamesResult rawgGameApi);

}
