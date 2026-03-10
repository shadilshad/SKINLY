package skinly.page.repository;

import skinly.page.model.UserTask;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserTaskRepository extends JpaRepository<UserTask, Long> {
    Optional<UserTask> findByName(String name);
}