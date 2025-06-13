package fontys.sem3.fanzone.logiclayer.ticketucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.domain.ticketdto.GetTicketBySeatIdResponse;
import fontys.sem3.fanzone.logiclayer.ticketucs.GetTicketBySeatIdUseCase;
import fontys.sem3.fanzone.repository.TicketRepository;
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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetTicketBySeatIdUseCaseImplTest {

    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private GetTicketBySeatIdUseCaseImpl getTicketBySeatIdUseCase;

    @Test
    void getTicketBySeatId() {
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

        CreateMatchRequest createMatchRequest=CreateMatchRequest.builder()
                .homeTeamId(1L)
                .awayTeamId(2L)
                .date(LocalDate.of(2020, 1, 1))
                .stadiumId(homeStadium.getId())
                .build();

        MatchEntity matchEntity = MatchEntity.builder()
                .id(1L)
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        SeatEntity seatEntity = SeatEntity.builder()
                .id(1L)
                .seatLabel("label")
                .seatSection(SeatSection.EAST)
                .match(matchEntity)
                .isAvailable(true)
                .build();

        TicketEntity ticket = TicketEntity.builder()
                .id(1L)
                .price(30)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .seat(seatEntity)
                .match(matchEntity)
                .build();

        when(ticketRepository.findBySeatId(any(Long.class))).thenReturn(ticket);

        GetTicketBySeatIdResponse response = getTicketBySeatIdUseCase.getTicketBySeatId(1L);

        assertNotNull(response);
        assertEquals(ticket.getId(), response.getTicket().getId());
        assertEquals(ticket.getDateAndTime(), response.getTicket().getDateTime());
        assertEquals(ticket.getPrice(), response.getTicket().getPrice());



        verify(ticketRepository).findBySeatId(eq(seatEntity.getId()));
    }

//    @Test
//    void getTicketBySeatId_WhenEmpty() {
//
//        StadiumEntity homeStadium = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        StadiumEntity awayStadium = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        TeamEntity homeTeamEntity=TeamEntity.builder()
//                .id(1L)
//                .name("Barcelona")
//                .abbreviation("BAR")
//                .stadium(homeStadium)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        TeamEntity awayTeamEntity=TeamEntity.builder()
//                .id(2L)
//                .name("PSV")
//                .abbreviation("PSV")
//                .stadium(awayStadium)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        MatchEntity matchEntity = MatchEntity.builder()
//                .id(1L)
//                .awayTeam(awayTeamEntity)
//                .homeTeam(homeTeamEntity)
//                .date(LocalDate.of(2020, 1, 1))
//                .stadium(homeStadium)
//                .build();
//
//        SeatEntity seatEntity = SeatEntity.builder()
//                .id(1L)
//                .seatLabel("label")
//                .seatSection(SeatSection.EAST)
//                .match(matchEntity)
//                .isAvailable(true)
//                .build();
//
//        TicketEntity ticket = TicketEntity.builder()
//                .id(1L)
//                .price(30)
//                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
//                .seat(seatEntity)
//                .match(matchEntity)
//                .build();
//
//        when(ticketRepository.findBySeatId(any(Long.class))).thenReturn(null);
//
//        GetTicketBySeatIdResponse response = getTicketBySeatIdUseCase.getTicketBySeatId(1L);
//
//        assertNull(response);
//
//        verify(ticketRepository).findBySeatId(eq(seatEntity.getId()));
//    }
}