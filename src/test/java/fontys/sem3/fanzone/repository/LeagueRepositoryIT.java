package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class LeagueRepositoryIT {

    @Autowired
    private LeagueRepository leagueRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void getAllLeagues() {

        LeagueEntity leagueEntity1 = LeagueEntity.builder()
                .leagueName("La Liga")
                .build();

        LeagueEntity leagueEntity2 = LeagueEntity.builder()
                .leagueName("Serie A")
                .build();



        entityManager.persist(leagueEntity1);
        entityManager.persist(leagueEntity2);

        entityManager.flush();

        List<LeagueEntity> leagues = leagueRepository.findAll(Sort.by(Sort.Order.asc("leagueName")));

        Assertions.assertEquals(2, leagues.size());
        Assertions.assertEquals(leagueEntity1.getLeagueName(), leagues.get(0).getLeagueName());
        Assertions.assertEquals(leagueEntity2.getLeagueName(), leagues.get(1).getLeagueName());

        Assertions.assertEquals(leagueEntity1.getId(), leagues.get(0).getId());
        Assertions.assertEquals(leagueEntity2.getId(), leagues.get(1).getId());
    }

}
