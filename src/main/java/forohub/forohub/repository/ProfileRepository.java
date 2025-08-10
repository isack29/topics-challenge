package forohub.forohub.repository;

import forohub.forohub.model.Profile;
import forohub.forohub.model.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long > {
}
