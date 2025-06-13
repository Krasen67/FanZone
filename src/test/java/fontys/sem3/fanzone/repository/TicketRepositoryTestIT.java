package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.repository.entities.*;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(SpringExtension.class)
@DataJpaTest
class TicketRepositoryTestIT {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private TicketRepository ticketRepository;

    @Test
    void saveTicket(){
        // First persist all required entities
        UserEntity userEntity = UserEntity.builder()
                .username("test")
                .password("test")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();
        entityManager.persist(userEntity);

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

        SeatEntity seatEntity = SeatEntity.builder()
                .seatLabel("label")
                .isAvailable(true)
                .match(matchEntity)
                .seatSection(SeatSection.EAST)
                .build();
        entityManager.persist(seatEntity);

        TicketEntity ticket = new TicketEntity();
        ticket.setPrice(12.99);
        ticket.setDateAndTime(LocalDateTime.now());
        ticket.setSeat(seatEntity);
        ticket.setMatch(matchEntity);

        TicketEntity savedTicket=ticketRepository.save(ticket);

        TicketEntity found = entityManager.find(TicketEntity.class, savedTicket.getId());

        Assertions.assertNotNull(found);
        Assertions.assertEquals(savedTicket.getId(), found.getId());
        Assertions.assertEquals(12.99, found.getPrice());
        Assertions.assertEquals(savedTicket.getDateAndTime(), found.getDateAndTime());
        Assertions.assertEquals(savedTicket.getMatch().getId(), found.getMatch().getId());
        Assertions.assertEquals(savedTicket.getSeat().getId(), found.getSeat().getId());
    }

    @Test
    void getTicketBySeatId() {
        // First persist all required entities
        UserEntity userEntity = UserEntity.builder()
                .username("test")
                .password("test")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();
        entityManager.persist(userEntity);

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

        SeatEntity seatEntity = SeatEntity.builder()
                .seatLabel("label")
                .isAvailable(true)
                .match(matchEntity)
                .seatSection(SeatSection.EAST)
                .build();
        entityManager.persist(seatEntity);

        TicketEntity ticket = new TicketEntity();
        ticket.setPrice(12.99);
        ticket.setDateAndTime(LocalDateTime.now());
        ticket.setSeat(seatEntity);
        ticket.setMatch(matchEntity);

        entityManager.persist(ticket);

        TicketEntity found = ticketRepository.findBySeatId(ticket.getSeat().getId());

        Assertions.assertNotNull(found);
        Assertions.assertEquals(ticket.getId(), found.getId());
    }
}