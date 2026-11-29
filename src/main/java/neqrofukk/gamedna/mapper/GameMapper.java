package neqrofukk.gamedna.mapper;

import neqrofukk.gamedna.dto.GameDto;
//import neqrofukk.gamedna.entity.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface GameMapper {

//    GameDto toDto(Game game);

//    @Mapping(target = "id", ignore = true)
//    Game toEntity(GameDto dto);

    // TODO Add implementation when lists will appear
    // TODO Separate methods per different usage (createRequest, updateRequest etc)
}
