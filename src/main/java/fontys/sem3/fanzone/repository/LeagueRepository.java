package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LeagueRepository extends JpaRepository<LeagueEntity, Long> {

    boolean existsByLeagueName(String leagueName);
}
