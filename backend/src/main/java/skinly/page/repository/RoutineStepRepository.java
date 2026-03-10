package skinly.page.repository;

import skinly.page.model.RoutineStep;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoutineStepRepository extends JpaRepository<RoutineStep, Long> {
    Optional<RoutineStep> findByName(String name);
}