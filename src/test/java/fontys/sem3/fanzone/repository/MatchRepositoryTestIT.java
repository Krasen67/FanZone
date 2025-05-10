package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.util.Assert;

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

//    @Test
//    public void testSavingMatch() {
//        StadiumEntity homeStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        StadiumEntity awayStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        TeamEntity homeTeamEntity=TeamEntity.builder()
//                .name("Barcelona")
//                .abbreviation("BAR")
//                .stadium(homeStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        TeamEntity awayTeamEntity=TeamEntity.builder()
//                .name("PSV")
//                .abbreviation("PSV")
//                .stadium(awayStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        MatchEntity match = new MatchEntity();
//        match.setHomeTeam(homeTeamEntity);
//        match.setAwayTeam(awayTeamEntity);
//        match.setStadium(homeStadiumEntity);
//        match.setDate(LocalDate.of(2020, 1, 1));
//
//
//        MatchEntity savedMatch = matchRepository.save(match);
//
//        MatchEntity found = entityManager.find(MatchEntity.class,savedMatch.getId());
//
//        assertNotNull(found);
//        Assertions.assertEquals(savedMatch.getId(), found.getId());
//        Assertions.assertEquals(match.getHomeTeam(), found.getHomeTeam());
//        Assertions.assertEquals(match.getAwayTeam(), found.getAwayTeam());
//    }

//    @Test
//    public void testFindAllMatches() {
//        StadiumEntity homeStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        StadiumEntity awayStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        TeamEntity homeTeamEntity=TeamEntity.builder()
//                .name("Barcelona")
//                .abbreviation("BAR")
//                .stadium(homeStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        TeamEntity awayTeamEntity=TeamEntity.builder()
//                .name("PSV")
//                .abbreviation("PSV")
//                .stadium(awayStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        MatchEntity match1 = new MatchEntity();
//        match1.setHomeTeam(homeTeamEntity);
//        match1.setAwayTeam(awayTeamEntity);
//        match1.setStadium(homeStadiumEntity);
//        match1.setDate(LocalDate.of(2020, 1, 1));
//
//
//        MatchEntity match2 = new MatchEntity();
//        match2.setHomeTeam(homeTeamEntity);
//        match2.setAwayTeam(awayTeamEntity);
//        match2.setStadium(homeStadiumEntity);
//        match2.setDate(LocalDate.of(2020, 1, 1));
//
//        entityManager.persist(match1);
//        entityManager.persist(match2);
//
//        List<MatchEntity> matches = matchRepository.findAll();
//
//        Assertions.assertEquals(2, matches.size());
//        Assertions.assertEquals(match1.getId(), matches.get(0).getId());
//        Assertions.assertEquals(match2.getId(), matches.get(1).getId());
//    }
    @Test
    public void testFindAllMatchesWhenEmpty() {
        StadiumEntity homeStadiumEntity = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        StadiumEntity awayStadiumEntity = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadiumEntity)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadiumEntity)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        MatchEntity match1 = new MatchEntity();
        match1.setHomeTeam(homeTeamEntity);
        match1.setAwayTeam(awayTeamEntity);
        match1.setStadium(homeStadiumEntity);
        match1.setDate(LocalDate.of(2020, 1, 1));


        MatchEntity match2 = new MatchEntity();
        match2.setHomeTeam(homeTeamEntity);
        match2.setAwayTeam(awayTeamEntity);
        match2.setStadium(homeStadiumEntity);
        match2.setDate(LocalDate.of(2020, 1, 1));

        List<MatchEntity> matches = matchRepository.findAll();

        Assertions.assertEquals(0, matches.size());
        Assertions.assertTrue(matches.isEmpty());
    }
//    @Test
//    public void testDeleteMatchById(){
//        StadiumEntity homeStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        StadiumEntity awayStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        TeamEntity homeTeamEntity=TeamEntity.builder()
//                .name("Barcelona")
//                .abbreviation("BAR")
//                .stadium(homeStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        TeamEntity awayTeamEntity=TeamEntity.builder()
//                .name("PSV")
//                .abbreviation("PSV")
//                .stadium(awayStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        MatchEntity match = new MatchEntity();
//        match.setHomeTeam(homeTeamEntity);
//        match.setAwayTeam(awayTeamEntity);
//        match.setStadium(homeStadiumEntity);
//        match.setDate(LocalDate.of(2020, 1, 1));
//
//
//
//        entityManager.persist(match);
//
//        matchRepository.deleteById(match.getId());
//
//        MatchEntity found = entityManager.find(MatchEntity.class,match.getId());
//
//        Assertions.assertNull(found);
//    }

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