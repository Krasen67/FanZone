package fontys.sem3.fanZone.logicLayer.ticketUCs.impl;

import fontys.sem3.fanZone.logicLayer.ticketUCs.DeleteTicketUseCase;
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
