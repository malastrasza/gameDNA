package neqrofukk.gamedna.controller.openapi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import neqrofukk.gamedna.client.dto.app.RawgGamesResponseSummary;
import neqrofukk.gamedna.dto.game.GameCreateRequest;
import neqrofukk.gamedna.dto.game.GamePatchRequest;
import neqrofukk.gamedna.dto.game.GameResponse;
import neqrofukk.gamedna.dto.game.GameUpdateRequest;
import neqrofukk.gamedna.dto.general.PageResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

@Tag(name = "Games", description = "Game library management")
public interface GameControllerInterface {

    @Operation(summary = "Get all games", description = "Sortable fields: id, title, rating. Default sort: title, id. Max page size: 100")
    @ApiResponse(responseCode = "200",
                 description = "Games returned")
    @ApiResponse(responseCode = "400",
                 description = "Wrong sort",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = @ExampleObject(name = "Unknown sort property", value = ApiExamples.INVALID_REQUEST_UNKNOWN_SORT_PROPERTY)))
    PageResponse<GameResponse> getAllGames(@ParameterObject Pageable pageable);

    @Operation(summary = "Get a game by id")
    @ApiResponse(responseCode = "200",
                 description = "Game found")
    @ApiResponse(responseCode = "400",
                 description = "Wrong id",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = {
                                             @ExampleObject(name = "Id lower than 1", value = ApiExamples.INVALID_REQUEST_ID_LOWER_THAN_1),
                                             @ExampleObject(name = "Id not a number", value = ApiExamples.INVALID_REQUEST_ID_NOT_A_NUMBER)}))
    @ApiResponse(responseCode = "404",
                 description = "Game not found",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = @ExampleObject(name = "Game not found", value = ApiExamples.GAME_NOT_FOUND)))
    GameResponse getGameById(@Parameter(description = "Game id", example = "1") @Min(1) Long id);

    @Operation(summary = "Create a game")
    @ApiResponse(responseCode = "201",
                 description = "Game created",
                 headers = @Header(name = "Location",
                                   description = "URI of the created game",
                                   schema = @Schema(type = "string")))
    @ApiResponse(responseCode = "400",
                 description = "Validation failed",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = @ExampleObject(name = "Body validation error", value = ApiExamples.INVALID_REQUEST_BODY)))
    ResponseEntity<GameResponse> createGame(@Valid GameCreateRequest game);

    @Operation(summary = "Update game", description = "Replaces all fields. Omitted optional fields are cleared.")
    @ApiResponse(responseCode = "200",
                 description = "Game updated")
    @ApiResponse(responseCode = "400",
                 description = "Wrong id or validation failed",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = {
                                            @ExampleObject(name = "Id lower than 1", value = ApiExamples.INVALID_REQUEST_ID_LOWER_THAN_1),
                                            @ExampleObject(name = "Id not a number", value = ApiExamples.INVALID_REQUEST_ID_NOT_A_NUMBER),
                                            @ExampleObject(name = "Body validation error", value = ApiExamples.INVALID_REQUEST_BODY)}))
    @ApiResponse(responseCode = "404",
                 description = "Game not found",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = @ExampleObject(name = "Game not found", value = ApiExamples.GAME_NOT_FOUND)))
    GameResponse updateGame(@Parameter(description = "Game id", example = "1") @Min(1) Long id, @Valid GameUpdateRequest game);

    @Operation(summary = "Patch game", description = "Updates only provided fields. Omitted or null fields stay unchanged.")
    @ApiResponse(responseCode = "200",
                 description = "Game patched")
    @ApiResponse(responseCode = "400",
                 description = "Wrong id or validation failed",
                 content = @Content(mediaType = "application/problem+json",
                         schema = @Schema(implementation = GameApiError.class),
                         examples = {
                                 @ExampleObject(name = "Id lower than 1", value = ApiExamples.INVALID_REQUEST_ID_LOWER_THAN_1),
                                 @ExampleObject(name = "Id not a number", value = ApiExamples.INVALID_REQUEST_ID_NOT_A_NUMBER),
                                 @ExampleObject(name = "Body validation error", value = ApiExamples.INVALID_REQUEST_BODY)}))
    @ApiResponse(responseCode = "404",
                 description = "Game not found",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = @ExampleObject(name = "Game not found", value = ApiExamples.GAME_NOT_FOUND)))
    GameResponse patchGame(@Parameter(description = "Game id", example = "1") @Min(1) Long id, @Valid GamePatchRequest game);

    @Operation(summary = "Delete a game")
    @ApiResponse(responseCode = "204",
                 description = "Game deleted")
    @ApiResponse(responseCode = "400",
                 description = "Wrong id",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = {
                                            @ExampleObject(name = "Id lower than 1", value = ApiExamples.INVALID_REQUEST_ID_LOWER_THAN_1),
                                            @ExampleObject(name = "Id not a number", value = ApiExamples.INVALID_REQUEST_ID_NOT_A_NUMBER)}))
    @ApiResponse(responseCode = "404",
                 description = "Game not found",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = @ExampleObject(name = "Game not found", value = ApiExamples.GAME_NOT_FOUND)))
    void deleteGame(@Parameter(description = "Game id", example = "1") @Min(1) Long id);

    @Operation(summary = "Get games from RawgAPI",
               description = "Returns the first page of results from the external RawgAPI")
    @ApiResponse(responseCode = "200",
                 description = "Games returned")
    @ApiResponse(responseCode = "502",
                 description = "Bad gateway",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class)))
    @ApiResponse(responseCode = "503",
                 description = "Service unavailable",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class),
                                    examples = @ExampleObject(name = "RawgAPI unavailable", value = ApiExamples.RAWG_API_UNAVAILABLE)))
    @ApiResponse(responseCode = "504",
                 description = "Timeout",
                 content = @Content(mediaType = "application/problem+json",
                                    schema = @Schema(implementation = GameApiError.class)))
    RawgGamesResponseSummary getAllRawgGames();

}
