package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class TeamRepositoryIT {
    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void getAllTeams(){
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        LeagueEntity leagueEntity1 = LeagueEntity.builder()
                .leagueName("La liga")
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .league(leagueEntity1)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        StadiumEntity awayStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        LeagueEntity leagueEntity2 = LeagueEntity.builder()
                .leagueName("Evredivisie")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .league(leagueEntity2)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        entityManager.persist(leagueEntity1);
        entityManager.persist(leagueEntity2);

        entityManager.persist(homeStadium);
        entityManager.persist(awayStadium);

        entityManager.persist(homeTeamEntity);
        entityManager.persist(awayTeamEntity);

        entityManager.flush();

        List<TeamEntity> foundTeams= teamRepository.findAll();

        Assertions.assertEquals(2, foundTeams.size());
        Assertions.assertEquals(homeTeamEntity.getId(), foundTeams.get(0).getId());
        Assertions.assertEquals(awayTeamEntity.getId(), foundTeams.get(1).getId());

        Assertions.assertEquals(homeTeamEntity.getName(), foundTeams.get(0).getName());
        Assertions.assertEquals(awayTeamEntity.getName(), foundTeams.get(1).getName());

    }

    @Test
    public void getTeamByName(){
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        LeagueEntity leagueEntity1 = LeagueEntity.builder()
                .leagueName("La liga")
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .league(leagueEntity1)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        StadiumEntity awayStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        LeagueEntity leagueEntity2 = LeagueEntity.builder()
                .leagueName("Evredivisie")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .league(leagueEntity2)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        entityManager.persist(leagueEntity1);
        entityManager.persist(leagueEntity2);

        entityManager.persist(homeStadium);
        entityManager.persist(awayStadium);

        entityManager.persist(homeTeamEntity);
        entityManager.persist(awayTeamEntity);

        entityManager.flush();

        TeamEntity foundTeams= teamRepository.findByName(homeTeamEntity.getName());

        Assertions.assertEquals(homeTeamEntity.getId(), foundTeams.getId());
        Assertions.assertEquals(homeTeamEntity.getName(), foundTeams.getName());
    }

    @Test
    public void getTeamByLeagueId(){
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        LeagueEntity leagueEntity1 = LeagueEntity.builder()
                .leagueName("La liga")
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .league(leagueEntity1)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        StadiumEntity awayStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        LeagueEntity leagueEntity2 = LeagueEntity.builder()
                .leagueName("Evredivisie")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .league(leagueEntity2)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        entityManager.persist(leagueEntity1);
        entityManager.persist(leagueEntity2);

        entityManager.persist(homeStadium);
        entityManager.persist(awayStadium);

        entityManager.persist(homeTeamEntity);
        entityManager.persist(awayTeamEntity);

        entityManager.flush();

        List<TeamEntity> foundTeams= teamRepository.findByLeague_Id(leagueEntity1.getId());

        Assertions.assertEquals(homeTeamEntity.getLeague().getId(), foundTeams.get(0).getLeague().getId());
        Assertions.assertEquals(homeTeamEntity.getId(), foundTeams.get(0).getId());
        Assertions.assertEquals(homeTeamEntity.getName(), foundTeams.get(0).getName());

    }

    @Test
    public void getTeamById(){
        StadiumEntity homeStadium = StadiumEntity.builder()
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        LeagueEntity leagueEntity1 = LeagueEntity.builder()
                .leagueName("La liga")
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .league(leagueEntity1)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        entityManager.persist(leagueEntity1);

        entityManager.persist(homeStadium);

        entityManager.persist(homeTeamEntity);

        entityManager.flush();

        TeamEntity foundTeams= teamRepository.findById(homeTeamEntity.getId()).get();

        Assertions.assertEquals(homeTeamEntity.getLeague().getId(), foundTeams.getLeague().getId());
        Assertions.assertEquals(homeTeamEntity.getId(), foundTeams.getId());
        Assertions.assertEquals(homeTeamEntity.getName(), foundTeams.getName());
        Assertions.assertEquals(homeTeamEntity.getName(), foundTeams.getName());
    }
}
