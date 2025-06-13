package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.domainclasses.OrderItem;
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
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class OrderRepositoryIT {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private OrderRepository orderRepository;

    @Test
    public void addOrder(){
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
                .league(leagueEntity)
                .build();
        entityManager.persist(homeTeamEntity);

        TeamEntity awayTeamEntity = TeamEntity.builder()
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .league(leagueEntity)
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

        // First create the order without items
        OrderEntity order = OrderEntity.builder()
                .orderTime(LocalDate.now())
                .user(userEntity)
                .orderItems(new ArrayList<>())
                .build();

        // Save the order to get an ID
        OrderEntity savedOrder = orderRepository.save(order);

        // Now create the order item with the saved order
        OrderItemEntity orderItem = OrderItemEntity.builder()
                .order(savedOrder)
                .ticket(ticket)
                .build();
        entityManager.persist(orderItem);

        // Update the order with the order item
        savedOrder.getOrderItems().add(orderItem);
        orderRepository.save(savedOrder);

        OrderEntity foundOrder = entityManager.find(OrderEntity.class, savedOrder.getId());

        assertNotNull(foundOrder);
        Assertions.assertEquals(savedOrder.getId(), foundOrder.getId());
        Assertions.assertEquals(savedOrder.getUser().getId(), foundOrder.getUser().getId());
        Assertions.assertEquals(1, foundOrder.getOrderItems().size());
    }
}
