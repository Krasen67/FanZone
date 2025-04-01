package fontys.sem3.fanZone.logicLayer.ticketImpl;

import fontys.sem3.fanZone.logicLayer.ticketUseCase.DeleteTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteTicketUseCaseImpl implements DeleteTicketUseCase {
    private final TicketDBManager ticketDBManager;

    public void deleteTicket(long ticketId) {
        ticketDBManager.deleteTicketById(ticketId);
    }
}
