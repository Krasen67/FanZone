package fontys.sem3.fanZone.logicLayer.ticketImpl;

import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketRequest;
import fontys.sem3.fanZone.domain.TicketType;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.validation.ConstraintViolationException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CreateTicketUseCaseImplTest {
    @Mock
    private TicketDBManager ticketDBManager;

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

        doNothing().when(ticketDBManager).addTicket(any(TicketEntity.class));

        createTicketUseCase.createTicket(createTicketRequest);

        verify(ticketDBManager).addTicket(eq(expectedTicketEntity));
    }
}