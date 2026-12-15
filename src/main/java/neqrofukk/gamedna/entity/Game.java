package neqrofukk.gamedna.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "game")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // Access level set, so developer mistakenly doesn't call empty constructor, since only Hibernate needs it
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO Add required annotations for validation
    @Column(nullable = false, length = 255)
    private String title;

    @Column(precision = 4, scale = 2)
    private BigDecimal rating;

    @Column(columnDefinition = "text")
    private String description;

    // Most optimal equals and hashcode pattern
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Game other)) return false;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Game.class.hashCode();
    }

    public Game(String title, BigDecimal rating, String description) {
        this.title = title;
        this.rating = rating;
        this.description = description;
    }

    public void update(String title, BigDecimal rating, String description) {
        this.title = title;
        this.rating = rating;
        this.description = description;
    }

    public void patch(String title, BigDecimal rating, String description) {
        if (title != null) {
            this.title = title;
        }
        if (rating != null) {
            this.rating = rating;
        }
        if (description != null) {
            this.description = description;
        }
    }
}

