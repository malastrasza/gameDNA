package neqrofukk.gamedna.dto;

public record GameDto(
        // TODO Add ID when I split this to response/request dto
        // TODO Add validations (nullable for title, column length or columnDefinition = "TEXT" for description)
        String title,
        Double rating,
        String description
) {
}
