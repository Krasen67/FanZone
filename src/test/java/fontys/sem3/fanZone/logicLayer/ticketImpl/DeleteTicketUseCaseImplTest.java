package fontys.sem3.fanZone.logicLayer.ticketImpl;

import fontys.sem3.fanZone.domain.TicketType;
import fontys.sem3.fanZone.logicLayer.ticketUCs.impl.DeleteTicketUseCaseImpl;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

@ExtendWith({MockitoExtension.class})
class DeleteTicketUseCaseImplTest {
    @Mock
    private TicketDBManager ticketDBManager;

    @InjectMocks
    private DeleteTicketUseCaseImpl deleteTicketUseCaseImpl;

    @Test
    void deleteTicket() {
        TicketEntity ticketEntity = TicketEntity.builder()
                .id(1L)
                .price(12.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.VIP)
                .build();


        doNothing().when(ticketDBManager).deleteTicketById(any(Long.class));

        deleteTicketUseCaseImpl.deleteTicket(ticketEntity.getId());

        verify(ticketDBManager).deleteTicketById(eq(ticketEntity.getId()));
    }



}