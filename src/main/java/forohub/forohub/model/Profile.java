package forohub.forohub.model;

import forohub.forohub.configuration.auditor.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "profiles")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Profile extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private String name;

    @ManyToMany(mappedBy = "profiles", fetch = FetchType.LAZY)
    private Set<User> users = new HashSet<>();

    public Profile(String name) {
        this.name = name;
    }

}
