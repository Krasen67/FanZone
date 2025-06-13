package fontys.sem3.fanzone.logiclayer.orderucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.OrderItem;
import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.domain.orderdto.AddOrderItemRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderResponse;
import fontys.sem3.fanzone.repository.*;
import fontys.sem3.fanzone.repository.entities.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddOrderUseCaseImplTest {

    @Mock
    OrderRepository orderRepository;

    @Mock
    OrderItemRepository orderItemRepository;

    @Mock
    UserRepository userRepository;

    @Mock
    TicketRepository ticketRepository;

    @Mock
    SeatRepository seatRepository;

    @Mock
    CartRepository cartRepository;

    @InjectMocks
    AddOrderUseCaseImpl addOrderUseCase;

    @Test
    void addOrder() {
        AddOrderItemRequest orderItemRequest = AddOrderItemRequest.builder()
                .ticketId(1L)
                .build();

        AddOrderRequest request = AddOrderRequest.builder()
                .userId(1L)
                .orderedItems(List.of(orderItemRequest))
                .date(LocalDate.now()) // Required for order creation
                .build();

        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        StadiumEntity stadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity homeTeam = TeamEntity.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(stadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        TeamEntity awayTeam = TeamEntity.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(stadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        MatchEntity match = MatchEntity.builder()
                .awayTeam(awayTeam)
                .homeTeam(homeTeam)
                .date(LocalDate.of(2025, 7, 1))
                .stadium(stadium)
                .build();

        SeatEntity seat = SeatEntity.builder()
                .id(1L)
                .seatLabel("label")
                .isAvailable(true)
                .match(match)
                .seatSection(SeatSection.EAST)
                .build();

        TicketEntity ticket = TicketEntity.builder()
                .id(1L)
                .price(30)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .seat(seat)
                .match(match)
                .build();

        OrderEntity savedOrder = OrderEntity.builder()
                .id(100L)
                .user(userEntity)
                .orderTime(LocalDate.now())
                .build();

        OrderItemEntity orderItem = OrderItemEntity.builder()
                .order(savedOrder)
                .ticket(ticket)
                .build();

        when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(userEntity));
        when(ticketRepository.findById(any(Long.class))).thenReturn(Optional.of(ticket));
        when(seatRepository.save(any(SeatEntity.class))).thenReturn(seat);
        when(orderRepository.save(any(OrderEntity.class))).thenReturn(savedOrder);
        doNothing().when(cartRepository).deleteByUser_IdAndTicket_Id(any(Long.class), any(Long.class));
        when(orderItemRepository.saveAll(any())).thenReturn(List.of(orderItem));

        AddOrderResponse response = addOrderUseCase.addOrder(request);

        assertNotNull(response);
        assertEquals(100L, response.getOrderId());

        verify(userRepository).findById(eq(userEntity.getId()));
        verify(ticketRepository).findById(eq(ticket.getId()));
        verify(seatRepository).save(eq(seat));
        verify(orderItemRepository).saveAll(List.of(orderItem));
        verify(cartRepository).deleteByUser_IdAndTicket_Id(eq(userEntity.getId()), eq(ticket.getId()));
        verify(orderRepository).save(any(OrderEntity.class));
    }
}