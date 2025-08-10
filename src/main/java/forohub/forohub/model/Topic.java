package forohub.forohub.model;

import forohub.forohub.configuration.auditor.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "topics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Topic extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private boolean status;

    private String message;

    //autor

    // Relación con User (autor del topic)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;
    //curse
    // Curso al que pertenece el topic
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    //answers
    // Relación con Answer (un Topic puede tener muchas respuestas)
    @OneToMany(
            mappedBy = "topic", // nombre del atributo en Answer
            cascade = CascadeType.ALL, // si borras un Topic, se borran sus respuestas
            orphanRemoval = true // elimina huérfanas si se quitan del Set
    )
    private Set<Answer> answers = new HashSet<>();

    public Topic(String title, String message, User author, Course course) {
        this.title = title;
        this.message = message;
        this.author = author;
        this.course = course;

    }


}
