package neqrofukk.gamedna.service;

import lombok.RequiredArgsConstructor;
import neqrofukk.gamedna.client.RawgGamesService;
import neqrofukk.gamedna.client.dto.app.RawgGamesResponseSummary;
import neqrofukk.gamedna.dto.game.GameCreateRequest;
import neqrofukk.gamedna.dto.game.GamePatchRequest;
import neqrofukk.gamedna.dto.game.GameResponse;
import neqrofukk.gamedna.dto.game.GameUpdateRequest;
import neqrofukk.gamedna.dto.general.PageResponse;
import neqrofukk.gamedna.entity.Game;
import neqrofukk.gamedna.exception.exceptions.gamedna.GameNotFoundException;
import neqrofukk.gamedna.exception.exceptions.gamedna.InvalidRequestException;
import neqrofukk.gamedna.mapper.GameMapper;
import neqrofukk.gamedna.repository.GameRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class GameService {
    private final RawgGamesService rawgGamesAPIService;
    private final GameRepository repository;
    private final GameMapper mapper;

    private static final Set<String> SORTABLE_FIELDS = Set.of("id", "title", "rating");

    // GameDNA: GET all games
    @Transactional(readOnly = true)
    public PageResponse<GameResponse> getAllGames(Pageable pageable) {
        validateSort(pageable.getSort());
        Page<Game> page = repository.findAll(pageable);
        return PageResponse.from(page.map(mapper::toDto));
    }

    // GameDNA: GET single game
    @Transactional(readOnly = true)
    public GameResponse getGameById(Long id) {
        Game game = repository.findById(id).orElseThrow(() -> new GameNotFoundException(id));
        return mapper.toDto(game);
    }

    // GameDNA: POST (create) single game
    @Transactional
    public GameResponse createGame(GameCreateRequest gameDto) {
        Game gameEntity = mapper.toEntity(gameDto);
        Game savedGame = repository.save(gameEntity);
        return mapper.toDto(savedGame);
    }

    // GameDNA: PUT (update) single game
    @Transactional
    public GameResponse updateGame(Long id, GameUpdateRequest gameDto) {
        Game gameEntity = repository.findById(id).orElseThrow(() -> new GameNotFoundException(id));
        gameEntity.update(gameDto.title(), gameDto.rating(), gameDto.description());
        return mapper.toDto(gameEntity);
    }

    // GameDNA: PATCH (partially update) single game
    @Transactional
    public GameResponse patchGame(Long id, GamePatchRequest gameDto) {
        Game gameEntity = repository.findById(id).orElseThrow(() -> new GameNotFoundException(id));
        gameEntity.patch(gameDto.title(), gameDto.rating(), gameDto.description());
        return mapper.toDto(gameEntity);
    }

    // GameDNA: DELETE single game
    @Transactional
    public void deleteGame(Long id) {
        Game gameEntity = repository.findById(id).orElseThrow(() -> new GameNotFoundException(id));
        repository.delete(gameEntity);
    }

    // RawgAPI: GET all games
    public RawgGamesResponseSummary getAllRawgGames() {
        return rawgGamesAPIService.getGames();
    }

    private void validateSort(Sort sort) {
        for (Sort.Order order : sort) {
            if (!SORTABLE_FIELDS.contains(order.getProperty())) {
                throw new InvalidRequestException("Unknown sort property: " + order.getProperty());
            }
        }
    }
}
