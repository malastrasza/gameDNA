package neqrofukk.gamedna.controller.openapi;

public final class ApiExamples {

    static final String INVALID_REQUEST_UNKNOWN_SORT_PROPERTY = """
            {
              "detail": "Unknown sort property: iddd",
              "instance": "/games",
              "status": 400,
              "title": "Invalid request",
              "code": "INVALID_REQUEST"
            }
            """;

    static final String GAME_NOT_FOUND = """
            {
              "detail": "Game with id: 999999 was not found",
              "instance": "/games/999999",
              "status": 404,
              "title": "Game not found",
              "code": "GAME_NOT_FOUND"
            }
            """;

    static final String INVALID_REQUEST_ID_LOWER_THAN_1 = """
            {
              "detail": "Validation failed",
              "instance": "/games/0",
              "status": 400,
              "title": "Invalid request",
              "errors": [
                {
                  "field": "id",
                  "message": "must be greater than or equal to 1"
                }
              ],
              "code": "INVALID_REQUEST"
            }
            """;

    static final String INVALID_REQUEST_ID_NOT_A_NUMBER = """
            {
              "detail": "Failed to convert 'id' with value: 'xyz'",
              "instance": "/games/xyz",
              "status": 400,
              "title": "Invalid request",
              "code": "INVALID_REQUEST"
            }
            """;

    static final String INVALID_REQUEST_BODY = """
            {
              "detail": "Validation failed",
              "instance": "/games",
              "status": 400,
              "title": "Invalid request",
              "errors": [
                {
                  "field": "title",
                  "message": "must not be blank"
                },
                {
                  "field": "rating",
                  "message": "must be less than or equal to 10.00"
                }
              ],
              "code": "INVALID_REQUEST"
            }
            """;

    static final String RAWG_API_UNAVAILABLE = """
            {
              "detail": "RawgAPI is unavailable",
              "instance": "/games/rawg",
              "status": 503,
              "title": "Rawg API service unavailable",
              "code": "RAWG_UNAVAILABLE"
            }
            """;

}
