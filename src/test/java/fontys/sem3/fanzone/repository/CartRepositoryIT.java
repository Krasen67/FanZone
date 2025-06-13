package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.domainclasses.CartItem;
import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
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

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class CartRepositoryIT {
    @Autowired
    private EntityManager entityManager;

    @Autowired
    private CartRepository cartRepository;

    @Test
    public void addItemToCart() {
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

        TicketEntity ticket = TicketEntity.builder()
                .price(30)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .seat(seatEntity)
                .match(matchEntity)
                .build();
        entityManager.persist(ticket);

        // Now create and persist the cart item
        CartItemEntity cartItemEntity = CartItemEntity.builder()
                .ticket(ticket)
                .user(userEntity)
                .build();

        CartItemEntity savedCartItem = cartRepository.save(cartItemEntity);

        CartItemEntity foundCartItem = entityManager.find(CartItemEntity.class, savedCartItem.getId());

        assertNotNull(foundCartItem);
        Assertions.assertEquals(savedCartItem.getId(), foundCartItem.getId());
        Assertions.assertEquals(savedCartItem.getUser().getId(), foundCartItem.getUser().getId());
        Assertions.assertEquals(savedCartItem.getTicket().getId(), foundCartItem.getTicket().getId());
    }

    @Test
    public void removeItemFromCart() {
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

        TicketEntity ticket = TicketEntity.builder()
                .price(30)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .seat(seatEntity)
                .match(matchEntity)
                .build();
        entityManager.persist(ticket);

        // Now create and persist the cart item
        CartItemEntity cartItemEntity = CartItemEntity.builder()
                .ticket(ticket)
                .user(userEntity)
                .build();

        entityManager.persist(cartItemEntity);

        cartRepository.deleteById(cartItemEntity.getId());

        CartItemEntity foundCartItem = entityManager.find(CartItemEntity.class, cartItemEntity.getId());

        Assertions.assertNull(foundCartItem);
    }
}
