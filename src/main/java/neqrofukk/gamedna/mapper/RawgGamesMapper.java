package neqrofukk.gamedna.mapper;

import neqrofukk.gamedna.client.dto.api.RawgGamesPlatforms;
import neqrofukk.gamedna.client.dto.api.RawgGamesResponse;
import neqrofukk.gamedna.client.dto.api.RawgGamesResult;
import neqrofukk.gamedna.client.dto.app.RawgGamesResponseSummary;
import neqrofukk.gamedna.client.dto.app.RawgGamesResultSummary;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface RawgGamesMapper {

    @Mapping(target = "games", source = "results")
    @Mapping(target = "hasNext", source = "next", qualifiedByName = "hasNext")
    RawgGamesResponseSummary toResponseSummary(RawgGamesResponse rawgGameApi);

    RawgGamesResultSummary toResultSummary(RawgGamesResult rawgGameApi);

    @Named("hasNext")
    default Boolean hasNext(String next) {
        return next != null; // Returns true if next exists
    }

    default String platformName(RawgGamesPlatforms item) {
        return item.platform() == null ? null : item.platform().name();
    }
}
