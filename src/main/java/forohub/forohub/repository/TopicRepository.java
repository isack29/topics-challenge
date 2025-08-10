package forohub.forohub.repository;

import forohub.forohub.model.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TopicRepository extends JpaRepository<Topic, Long > {
    Topic findByTitle(String title);

    Optional<Topic> findByTitleAndMessage(String title, String message);
}
