//package neqrofukk.gamedna.entity;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import lombok.AccessLevel;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//
////@Entity // TODO uncomment when database is added
//@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED) // Access level set, so developer mistakenly doesn't call empty constructor, since only Hibernate needs it
//public class Game {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String title;
//
//    private Double rating;
//
//    private String description;
//
//    // Most optimal equals and hashcode pattern
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof Game other)) return false;
//        return id != null && id.equals(other.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return Game.class.hashCode();
//    }
//
//    public Game(String title, Double rating, String description) {
//        this.title = title;
//        this.rating = rating;
//        this.description = description;
//    }
//}
//
