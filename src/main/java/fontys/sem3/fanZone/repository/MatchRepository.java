package fontys.sem3.fanZone.repository;

import fontys.sem3.fanZone.domain.Match;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<MatchEntity, Long> {
}
