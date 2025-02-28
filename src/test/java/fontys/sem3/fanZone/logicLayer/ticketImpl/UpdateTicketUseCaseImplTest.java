package fontys.sem3.fanZone.logicLayer.ticketImpl;

import fontys.sem3.fanZone.entityLayer.ticketDTO.TicketType;
import fontys.sem3.fanZone.entityLayer.ticketDTO.UpdateTicketRequest;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateTicketUseCaseImplTest {
    @Mock
    private TicketDBManager dbManager;

    @InjectMocks
    private UpdateTicketUseCaseImpl updateTicketUseCase;
    @Test
    void testUpdateTicket() {
        UpdateTicketRequest updateTicketRequest = UpdateTicketRequest.builder()
                .id(1L)
                .price(9.99)
                .dateAndTime(LocalDateTime.of(2020, 1, 1, 1, 0))
                .ticketType(TicketType.Student)
                .build();

        TicketEntity existingTicket = TicketEntity.builder()
                .id(1L)
                .price(12.99)
                .dateAndTime(LocalDateTime.of(2020, 1, 1, 1, 0))
                .ticketType(TicketType.VIP)
                .build();

        when(dbManager.getTicketById(any(Long.class))).thenReturn(existingTicket);

        updateTicketUseCase.updateTicket(updateTicketRequest);

        assertEquals(updateTicketRequest.getPrice(), existingTicket.getPrice());
        assertEquals(updateTicketRequest.getTicketType(), existingTicket.getTicketType());

        verify(dbManager).getTicketById(eq(updateTicketRequest.getId()));

    }
}