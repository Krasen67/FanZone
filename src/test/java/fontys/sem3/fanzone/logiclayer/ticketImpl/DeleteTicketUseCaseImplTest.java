package fontys.sem3.fanzone.logiclayer.ticketImpl;

import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import fontys.sem3.fanzone.logiclayer.ticketucs.impl.DeleteTicketUseCaseImpl;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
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
    private TicketRepository ticketRepository;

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


        doNothing().when(ticketRepository).deleteById(any(Long.class));

        deleteTicketUseCaseImpl.deleteTicket(ticketEntity.getId());

        verify(ticketRepository).deleteById(eq(ticketEntity.getId()));
    }



}