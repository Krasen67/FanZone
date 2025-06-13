package fontys.sem3.fanzone.logiclayer.cartucs.impl;

import fontys.sem3.fanzone.domain.cartdto.AddToCartRequest;
import fontys.sem3.fanzone.domain.cartdto.AddToCartResponse;
import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.repository.CartRepository;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AddToCartUseCaseImplTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AddToCartUseCaseImpl addToCartUseCase;


    @Test
    void addToCartUseCase() {
        AddToCartRequest request = AddToCartRequest.builder()
                .ticketId(1L)
                .userId(1L)
                .build();

        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .username("test")
                .password("test")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        StadiumEntity homeStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        StadiumEntity awayStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        MatchEntity matchEntity = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        SeatEntity seatEntity = SeatEntity.builder()
                .id(1L)
                .seatLabel("label")
                .isAvailable(true)
                .match(matchEntity)
                .seatSection(SeatSection.EAST)
                .build();

        TicketEntity ticket = TicketEntity.builder()
                .id(1L)
                .price(30)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .seat(seatEntity)
                .match(matchEntity)
                .build();

        AddToCartResponse expectedResponse = AddToCartResponse.builder()
                .cartItemId(1L)
                .build();

        CartItemEntity expectedCartItemEntity = CartItemEntity.builder()
                .user(userEntity)
                .ticket(ticket)
                .build();

        when(cartRepository.save(any(CartItemEntity.class))).thenReturn(expectedCartItemEntity);
        when(userRepository.findById(any(Long.class))).thenReturn(Optional.ofNullable(userEntity));
        when(ticketRepository.findById(any(Long.class))).thenReturn(Optional.ofNullable(ticket));

        AddToCartResponse response = addToCartUseCase.addItemToCart(request);

        verify(cartRepository).save(eq(expectedCartItemEntity));
        verify(userRepository).findById(eq(userEntity.getId()));
        verify(ticketRepository).findById(eq(ticket.getId()));
    }

}