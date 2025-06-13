package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.repository.entities.*;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(SpringExtension.class)
@DataJpaTest
class MatchRepositoryTestIT {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private MatchRepository matchRepository;

    @Test
    public void testSavingMatch() {
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(homeStadium);

        StadiumEntity awayStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(awayStadium);

        // Create and persist a league
        LeagueEntity leagueEntity = LeagueEntity.builder()
                .leagueName("Premier League")
                .build();
        entityManager.persist(leagueEntity);

        TeamEntity homeTeamEntity = TeamEntity.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)  // Set the league
                .build();
        entityManager.persist(homeTeamEntity);

        TeamEntity awayTeamEntity = TeamEntity.builder()
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)  // Set the league
                .build();
        entityManager.persist(awayTeamEntity);

        MatchEntity matchEntity = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();


        MatchEntity savedMatch = matchRepository.save(matchEntity);

        MatchEntity found = entityManager.find(MatchEntity.class,savedMatch.getId());

        assertNotNull(found);
        assertEquals(savedMatch.getId(), found.getId());
        assertEquals(savedMatch.getHomeTeam(), found.getHomeTeam());
        assertEquals(savedMatch.getAwayTeam(), found.getAwayTeam());
    }

    @Test
    public void testGetMatchById() {
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(homeStadium);

        StadiumEntity awayStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(awayStadium);

        // Create and persist a league
        LeagueEntity leagueEntity = LeagueEntity.builder()
                .leagueName("Premier League")
                .build();
        entityManager.persist(leagueEntity);

        TeamEntity homeTeamEntity = TeamEntity.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)  // Set the league
                .build();
        entityManager.persist(homeTeamEntity);

        TeamEntity awayTeamEntity = TeamEntity.builder()
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)  // Set the league
                .build();
        entityManager.persist(awayTeamEntity);


        MatchEntity matchEntity = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        entityManager.persist(matchEntity);
        entityManager.flush();

        MatchEntity found = matchRepository.findById(matchEntity.getId()).orElse(null);

        assertNotNull(found);
        assertEquals(matchEntity.getId(), found.getId());
        assertEquals("Barcelona", found.getHomeTeam().getName());
        assertEquals("PSV", found.getAwayTeam().getName());
        assertEquals(LocalDate.of(2020, 1, 1), found.getDate());
    }

    @Test
    public void testFindMatchesWithoutTickets_ReturnsOnlyMatchesWithNoTickets() {
        // Setup common test data
        StadiumEntity stadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(stadium);

        LeagueEntity league = LeagueEntity.builder()
                .leagueName("Premier League")
                .build();
        entityManager.persist(league);

        TeamEntity homeTeam = TeamEntity.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(stadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(league)
                .build();
        entityManager.persist(homeTeam);

        TeamEntity awayTeam = TeamEntity.builder()
                .name("PSV")
                .abbreviation("PSV")
                .stadium(stadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(league)
                .build();
        entityManager.persist(awayTeam);

        // Create match WITHOUT tickets (should be returned)
        MatchEntity matchWithoutTickets = MatchEntity.builder()
                .awayTeam(awayTeam)
                .homeTeam(homeTeam)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(stadium)
                .build();
        entityManager.persist(matchWithoutTickets);

        // Create match WITH tickets (should NOT be returned)
        MatchEntity matchWithTickets = MatchEntity.builder()
                .awayTeam(awayTeam)
                .homeTeam(homeTeam)
                .date(LocalDate.of(2020, 1, 2))
                .stadium(stadium)
                .build();
        entityManager.persist(matchWithTickets);

        SeatEntity seatEntity = SeatEntity.builder()
                .seatLabel("label")
                .isAvailable(true)
                .match(matchWithTickets)
                .seatSection(SeatSection.EAST)
                .build();
        entityManager.persist(seatEntity);

        // Create VALID tickets for the second match with all required fields
        TicketEntity ticket = TicketEntity.builder()
                .match(matchWithTickets)
                .price(30)
                .seat(seatEntity)  // Required field
                .dateAndTime(LocalDateTime.of(2020, 1, 2, 15, 0))  // Required field
                .build();
        entityManager.persist(ticket);

        entityManager.flush();

        // Execute query
        List<MatchEntity> result = matchRepository.findMatchesWithoutTickets();

        // Verify results
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(matchWithoutTickets.getId(), result.get(0).getId());
    }

    @Test
    public void testGetMatchByTeamName() {
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(homeStadium);

        StadiumEntity awayStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(awayStadium);

        // Create and persist a league
        LeagueEntity leagueEntity = LeagueEntity.builder()
                .leagueName("Premier League")
                .build();
        entityManager.persist(leagueEntity);

        TeamEntity homeTeamEntity = TeamEntity.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)  // Set the league
                .build();
        entityManager.persist(homeTeamEntity);

        TeamEntity awayTeamEntity = TeamEntity.builder()
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)  // Set the league
                .build();
        entityManager.persist(awayTeamEntity);


        MatchEntity matchEntity = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        entityManager.persist(matchEntity);
        entityManager.flush();

        TeamEntity homeTeamForSecondMatch = TeamEntity.builder()
                .name("Real Madrid")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)  // Set the league
                .build();
        entityManager.persist(homeTeamForSecondMatch);

        MatchEntity matchWithDifferentHomeTeam = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamForSecondMatch)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();
        entityManager.persist(matchWithDifferentHomeTeam);

        Pageable pageable = PageRequest.of(0, 10);
        Page<MatchEntity> barcelonaMatches = matchRepository.findByTeamName("Barcelona", pageable);

        assertNotNull(barcelonaMatches);
        assertEquals(1, barcelonaMatches.getTotalElements());
        assertEquals(matchEntity.getId(), barcelonaMatches.getContent().get(0).getId());
        assertEquals("Barcelona", barcelonaMatches.getContent().get(0).getHomeTeam().getName());

        // Test 2: Find PSV matches (should return both as away team)
        Page<MatchEntity> psvMatches = matchRepository.findByTeamName("PSV", pageable);

        assertNotNull(psvMatches);
        assertEquals(2, psvMatches.getTotalElements());
        assertTrue(psvMatches.getContent().stream()
                .allMatch(m -> m.getAwayTeam().getName().equals("PSV")));
    }

    @Test
    public void testGetMatchByLeagueId() {
        // Setup test data
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium 1")
                .location("London")
                .capacity(1234)
                .build();
        entityManager.persist(homeStadium);

        StadiumEntity awayStadium = StadiumEntity.builder()
                .name("Stadium 2")
                .location("Madrid")
                .capacity(1234)
                .build();
        entityManager.persist(awayStadium);

        // Create leagues
        LeagueEntity premierLeague = LeagueEntity.builder()
                .leagueName("Premier League")
                .build();
        entityManager.persist(premierLeague);

        LeagueEntity laLiga = LeagueEntity.builder()
                .leagueName("La Liga")
                .build();
        entityManager.persist(laLiga);

        // Create teams for Premier League
        TeamEntity arsenal = TeamEntity.builder()
                .name("Arsenal")
                .abbreviation("ARS")
                .stadium(homeStadium)
                .yearFormed(1886)
                .logoURL("http/asd")
                .league(premierLeague)
                .build();
        entityManager.persist(arsenal);

        TeamEntity manCity = TeamEntity.builder()
                .name("Manchester City")
                .abbreviation("MCI")
                .stadium(awayStadium)
                .yearFormed(1880)
                .logoURL("http/asd")
                .league(premierLeague)
                .build();
        entityManager.persist(manCity);

        // Create teams for La Liga
        TeamEntity barcelona = TeamEntity.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1899)
                .logoURL("http/asd")
                .league(laLiga)
                .build();
        entityManager.persist(barcelona);

        TeamEntity realMadrid = TeamEntity.builder()
                .name("Real Madrid")
                .abbreviation("RMA")
                .stadium(awayStadium)
                .yearFormed(1902)
                .logoURL("http/asd")
                .league(laLiga)
                .build();
        entityManager.persist(realMadrid);

        // Create matches for Premier League
        MatchEntity premierLeagueMatch = MatchEntity.builder()
                .awayTeam(manCity)
                .homeTeam(arsenal)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();
        entityManager.persist(premierLeagueMatch);

        // Create matches for La Liga
        MatchEntity laLigaMatch = MatchEntity.builder()
                .awayTeam(realMadrid)
                .homeTeam(barcelona)
                .date(LocalDate.of(2020, 1, 2))
                .stadium(homeStadium)
                .build();
        entityManager.persist(laLigaMatch);

        entityManager.flush();

        // Test Premier League matches
        Pageable pageable = PageRequest.of(0, 10);
        Page<MatchEntity> premierLeagueMatches = matchRepository.findByLeagueId(premierLeague.getId(), pageable);

        assertNotNull(premierLeagueMatches);
        assertEquals(1, premierLeagueMatches.getTotalElements());
        assertEquals(premierLeagueMatch.getId(), premierLeagueMatches.getContent().get(0).getId());
        assertEquals(premierLeague.getId(), premierLeagueMatches.getContent().get(0).getHomeTeam().getLeague().getId());

        // Test La Liga matches
        Page<MatchEntity> laLigaMatches = matchRepository.findByLeagueId(laLiga.getId(), pageable);

        assertNotNull(laLigaMatches);
        assertEquals(1, laLigaMatches.getTotalElements());
        assertEquals(laLiga.getId(), laLigaMatches.getContent().get(0).getHomeTeam().getLeague().getId());
    }
}