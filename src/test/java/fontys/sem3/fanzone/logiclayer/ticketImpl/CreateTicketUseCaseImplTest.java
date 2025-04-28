package fontys.sem3.fanzone.logiclayer.ticketImpl;

import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import fontys.sem3.fanzone.logiclayer.ticketucs.impl.CreateTicketUseCaseImpl;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateTicketUseCaseImplTest {
    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private CreateTicketUseCaseImpl createTicketUseCase;

    @Test
    public void createTicket() {
        CreateTicketRequest createTicketRequest = CreateTicketRequest.builder()
                .price(12.99)
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(TicketType.VIP)
                .build();

        TicketEntity expectedTicketEntity = TicketEntity.builder()
                .price(createTicketRequest.getPrice())
                .date(LocalDate.of(2020, 1, 1))
                .ticketType(createTicketRequest.getTicketType())
                .build();

        when(ticketRepository.save(any(TicketEntity.class))).thenReturn(expectedTicketEntity);

        createTicketUseCase.createTicket(createTicketRequest);

        verify(ticketRepository).save(eq(expectedTicketEntity));
    }
}