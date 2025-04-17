package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.MatchEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.util.Assert;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(SpringExtension.class)
@DataJpaTest
class MatchRepositoryTestIT {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private MatchRepository matchRepository;

    @Test
    public void testSavingMatch() {
        MatchEntity match = new MatchEntity();
        match.setHomeTeamName("Barcelona");
        match.setAwayTeamName("PSV");
        match.setStadiumId(1L);
        match.setDate(LocalDate.of(2020, 1, 1));


        MatchEntity savedMatch = matchRepository.save(match);

        MatchEntity found = entityManager.find(MatchEntity.class,savedMatch.getId());

        assertNotNull(found);
        Assertions.assertEquals(savedMatch.getId(), found.getId());
        Assertions.assertEquals(match.getHomeTeamName(), found.getHomeTeamName());
        Assertions.assertEquals(match.getAwayTeamName(), found.getAwayTeamName());
    }

    @Test
    public void testFindAllMatches() {
        MatchEntity match1 = new MatchEntity();
        match1.setHomeTeamName("Barcelona");
        match1.setAwayTeamName("PSV");
        match1.setStadiumId(1L);
        match1.setDate(LocalDate.of(2020, 1, 1));

        MatchEntity match2 = new MatchEntity();
        match2.setHomeTeamName("Real Madrid");
        match2.setAwayTeamName("Ajax");
        match2.setStadiumId(2L);
        match2.setDate(LocalDate.of(2020, 1, 1));

        entityManager.persist(match1);
        entityManager.persist(match2);

        List<MatchEntity> matches = matchRepository.findAll();

        Assertions.assertEquals(2, matches.size());
        Assertions.assertEquals(match1.getId(), matches.get(0).getId());
        Assertions.assertEquals(match2.getId(), matches.get(1).getId());
    }
    @Test
    public void testFindAllMatchesWhenEmpty() {
        MatchEntity match1 = new MatchEntity();
        match1.setHomeTeamName("Barcelona");
        match1.setAwayTeamName("PSV");
        match1.setStadiumId(1L);
        match1.setDate(LocalDate.of(2020, 1, 1));

        MatchEntity match2 = new MatchEntity();
        match2.setHomeTeamName("Real Madrid");
        match2.setAwayTeamName("Ajax");
        match2.setStadiumId(2L);
        match2.setDate(LocalDate.of(2020, 1, 1));

        List<MatchEntity> matches = matchRepository.findAll();

        Assertions.assertEquals(0, matches.size());
        Assertions.assertTrue(matches.isEmpty());
    }
    @Test
    public void testDeleteMatchById(){
        MatchEntity match = new MatchEntity();
        match.setHomeTeamName("Barcelona");
        match.setAwayTeamName("PSV");
        match.setStadiumId(1L);
        match.setDate(LocalDate.of(2020, 1, 1));


        entityManager.persist(match);

        matchRepository.deleteById(match.getId());

        MatchEntity found = entityManager.find(MatchEntity.class,match.getId());

        Assertions.assertNull(found);
    }

//    @Test
//    public void testUpdatingMatch() {
//        MatchEntity match = new MatchEntity();
//        match.setHomeTeamName("Barcelona");
//        match.setAwayTeamName("PSV");
//        match.setStadiumId(1L);
//        match.setDate(LocalDate.of(2020, 1, 1));
//
//
//        MatchEntity savedMatch = matchRepository.save(match);
//
//
//        savedMatch.setAwayTeamName("Ajax");
//        savedMatch.setHomeTeamName("Real Madrid");
//
//        MatchEntity updatedMatch = matchRepository.save(savedMatch);
//
//        Assertions.assertEquals(savedMatch.getId(), updatedMatch.getId());
//        Assertions.assertEquals("Real Madrid", updatedMatch.getHomeTeamName());
//        Assertions.assertEquals("Ajax", updatedMatch.getAwayTeamName());
//
//    }
}