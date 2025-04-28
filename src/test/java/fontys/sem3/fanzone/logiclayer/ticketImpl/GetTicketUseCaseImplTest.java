package fontys.sem3.fanzone.logiclayer.ticketImpl;

import fontys.sem3.fanzone.domain.domainclasses.Ticket;
import fontys.sem3.fanzone.domain.ticketdto.GetAllTicketsResponse;
import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import fontys.sem3.fanzone.logiclayer.ticketucs.impl.GetTicketUseCaseImpl;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetTicketUseCaseImplTest {
    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private GetTicketUseCaseImpl getTicketUseCase;

    @Test
    void getAllTickets() {
        TicketEntity ticketEntity = TicketEntity.builder()
                .price(12.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.VIP)
                .build();
        TicketEntity ticketEntity2 = TicketEntity.builder()
                .price(9.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.STUDENT)
                .build();

        when(ticketRepository.findAll()).thenReturn(List.of(ticketEntity, ticketEntity2));

        GetAllTicketsResponse actualResult = getTicketUseCase.getTickets();

        Ticket ticket = Ticket.builder()
                .price(12.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.VIP)
                .build();
        Ticket ticket2 = Ticket.builder()
                .price(9.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.STUDENT)
                .build();

        GetAllTicketsResponse expectedResult= GetAllTicketsResponse.builder()
                .tickets(List.of(ticket,ticket2))
                .build();

        assertEquals(expectedResult,actualResult);
        verify(ticketRepository).findAll();
    }

    @Test
    void getTickets_whenThereAreNoTickets() {
        when(ticketRepository.findAll()).thenReturn(List.of());

        GetAllTicketsResponse actualResult = getTicketUseCase.getTickets();


        GetAllTicketsResponse expectedResult= GetAllTicketsResponse.builder()
                .tickets(List.of())
                .build();

        assertEquals(expectedResult,actualResult);
        verify(ticketRepository).findAll();
    }

}