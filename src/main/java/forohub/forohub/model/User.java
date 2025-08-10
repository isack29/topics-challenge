package forohub.forohub.model;

import forohub.forohub.configuration.auditor.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String password;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_profiles", // nombre de la tabla intermedia
            joinColumns = @JoinColumn(name = "user_id"), // FK hacia User
            inverseJoinColumns = @JoinColumn(name = "profile_id") // FK hacia Profile
    )
    private Set<Profile> profiles = new HashSet<>(); // Mejor usar Set en lugar de List o ArrayList

    // Relación con Topic
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Topic> topics = new HashSet<>();

    // Relación con answers
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Answer> answers = new HashSet<>();

    // Relación con refresh tokens
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<RefreshToken> refreshTokens = new HashSet<>();


}
