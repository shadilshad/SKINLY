package skinly.page.repository;

import skinly.page.model.SkinType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SkinTypeRepository extends JpaRepository<SkinType, Long> {
    Optional<SkinType> findByName(String name);
}