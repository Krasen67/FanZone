package fontys.sem3.fanzone.logiclayer.ticketImpl;

import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import fontys.sem3.fanzone.domain.ticketdto.UpdateTicketRequest;
import fontys.sem3.fanzone.logiclayer.ticketucs.impl.UpdateTicketUseCaseImpl;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateTicketUseCaseImplTest {
    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private UpdateTicketUseCaseImpl updateTicketUseCase;
    @Test
    void testUpdateTicket() {
        UpdateTicketRequest updateTicketRequest = UpdateTicketRequest.builder()
                .id(1L)
                .price(9.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.STUDENT)
                .build();

        TicketEntity existingTicket = TicketEntity.builder()
                .id(1L)
                .price(12.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.VIP)
                .build();

        when(ticketRepository.findById(any(Long.class))).thenReturn(Optional.of(existingTicket));

        updateTicketUseCase.updateTicket(updateTicketRequest);

        assertEquals(updateTicketRequest.getPrice(), existingTicket.getPrice());
        assertEquals(updateTicketRequest.getTicketType(), existingTicket.getTicketType());

        verify(ticketRepository).findById(eq(updateTicketRequest.getId()));

    }
}