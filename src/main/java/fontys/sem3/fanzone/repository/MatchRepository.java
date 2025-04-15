package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.MatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<MatchEntity, Long> {
}
