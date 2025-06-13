package fontys.sem3.fanzone.logiclayer.cartucs.impl;

import fontys.sem3.fanzone.domain.cartdto.GetCartItemsByUserIdResponse;
import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.repository.CartRepository;
import fontys.sem3.fanzone.repository.entities.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetCartItemsByUserIdUseCaseImplTest {

    @Mock
    private CartRepository cartRepository;

    @InjectMocks
    private GetCartItemsByUserIdUseCaseImpl getCartItemsByUserIdUseCase;


    @Test
    void getCartItemsByUserIdUseCase() {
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

        CartItemEntity cartItemEntity = CartItemEntity.builder()
                .user(userEntity)
                .ticket(ticket)
                .build();



        when(cartRepository.findByUser_Id(any(Long.class))).thenReturn(List.of(cartItemEntity));

        GetCartItemsByUserIdResponse response = getCartItemsByUserIdUseCase.getCartItemsByUserId(userEntity.getId());

        verify(cartRepository).findByUser_Id(eq(userEntity.getId()));

        assertNotNull(response);
        assertEquals(1, response.getCartItems().size());
        assertEquals(ticket.getId(), response.getCartItems().get(0).getTicket().getId());
        assertEquals(userEntity.getId(), response.getCartItems().get(0).getUser().getId());

    }

    @Test
    void getCartItemsByUserIdUseCaseWhenEmpty() {
        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .username("test")
                .password("test")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(cartRepository.findByUser_Id(any(Long.class))).thenReturn(List.of());

        GetCartItemsByUserIdResponse response = getCartItemsByUserIdUseCase.getCartItemsByUserId(userEntity.getId());

        assertTrue(response.getCartItems().isEmpty());
        verify(cartRepository).findByUser_Id(eq(userEntity.getId()));
    }
}