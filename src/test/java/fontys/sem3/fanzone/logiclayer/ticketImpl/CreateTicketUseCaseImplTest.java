package fontys.sem3.fanzone.logiclayer.ticketImpl;

import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketResponse;
import fontys.sem3.fanzone.logiclayer.seatucs.impl.GenerateSeatUseCaseImpl;
import fontys.sem3.fanzone.logiclayer.ticketucs.impl.CreateTicketUseCaseImpl;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.SeatRepository;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateTicketUseCaseImplTest {
    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private SeatRepository seatRepository;

    @Mock
    private GenerateSeatUseCaseImpl generateSeatUseCase;

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private SimpMessagingTemplate messagingTemplate;

    @InjectMocks
    private CreateTicketUseCaseImpl createTicketUseCase;

    @Test
    void createTicket() {
        CreateTicketRequest createTicketRequest = CreateTicketRequest.builder()
                .price(12.99)
                .dateTime(LocalDateTime.now())
                .matchId(1L)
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

        MatchEntity matchEntity = MatchEntity.builder()
                .id(1L)
                .awayTeam(awayTeam)
                .homeTeam(homeTeam)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(stadium)
                .build();

        SeatEntity seatEntity = SeatEntity.builder()
                .id(1L)
                .seatLabel("label")
                .seatSection(SeatSection.EAST)
                .match(matchEntity)
                .isAvailable(true)
                .build();

        TicketEntity expectedTicketEntity = TicketEntity.builder()
                .price(createTicketRequest.getPrice())
                .dateAndTime(createTicketRequest.getDateTime())
                .match(matchEntity)
                .seat(seatEntity)
                .build();

        when(ticketRepository.save(any(TicketEntity.class))).thenReturn(expectedTicketEntity);
        doNothing().when(generateSeatUseCase).generateSeats(any(Long.class));
        when(seatRepository.findByMatch_Id(any(Long.class))).thenReturn(List.of(seatEntity));
        when(matchRepository.findById(any(Long.class))).thenReturn(Optional.of(matchEntity));
        doNothing().when(messagingTemplate).convertAndSend(any(String.class), any(Object.class));

        CreateTicketResponse response = createTicketUseCase.createTicket(createTicketRequest);

        assertNotNull(response);
        verify(ticketRepository).save(any(TicketEntity.class));
        verify(generateSeatUseCase).generateSeats(eq(matchEntity.getId()));
        verify(matchRepository).findById(eq(matchEntity.getId()));
        verify(seatRepository).findByMatch_Id(eq(matchEntity.getId()));
        verify(messagingTemplate).convertAndSend(any(String.class), any(Object.class));
    }
}