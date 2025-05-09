package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
public interface TeamRepository extends JpaRepository<TeamEntity, Long> {
    TeamEntity findByName(String name);

    List<TeamEntity> findByLeague_Id(Long leagueId);

}
