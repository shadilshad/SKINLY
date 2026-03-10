package skinly.page.repository;

import skinly.page.model.DietTip;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DietTipRepository extends JpaRepository<DietTip, Long> {
    Optional<DietTip> findByName(String name);
}