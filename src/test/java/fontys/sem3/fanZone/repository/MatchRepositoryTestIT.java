package fontys.sem3.fanZone.repository;

import fontys.sem3.fanZone.domain.Match;
import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;

@DataJpaTest
class MatchRepositoryTestIT {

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

        Optional<MatchEntity> found = matchRepository.findById(savedMatch.getId());

        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals(savedMatch.getId(), found.get().getId());
        Assertions.assertEquals(match.getHomeTeamName(), found.get().getHomeTeamName());
        Assertions.assertEquals(match.getAwayTeamName(), found.get().getAwayTeamName());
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

        MatchEntity savedMatch1 = matchRepository.save(match1);
        MatchEntity savedMatch2 = matchRepository.save(match2);

        List<MatchEntity> matches = matchRepository.findAll();

        Assertions.assertEquals(2, matches.size());
        Assertions.assertEquals(savedMatch1.getId(), matches.get(0).getId());
        Assertions.assertEquals(savedMatch2.getId(), matches.get(1).getId());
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


        MatchEntity savedMatch = matchRepository.save(match);

        matchRepository.deleteById(savedMatch.getId());

        Optional<MatchEntity> found = matchRepository.findById(savedMatch.getId());

        Assertions.assertFalse(found.isPresent());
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