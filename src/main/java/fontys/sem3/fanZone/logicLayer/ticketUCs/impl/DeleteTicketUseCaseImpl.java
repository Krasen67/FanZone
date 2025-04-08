package fontys.sem3.fanZone.logicLayer.ticketUCs.impl;

import fontys.sem3.fanZone.logicLayer.ticketUCs.DeleteTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.TicketRepository;
import javax.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteTicketUseCaseImpl implements DeleteTicketUseCase {
    private final TicketRepository ticketRepository;

    @Transactional
    public void deleteTicket(long ticketId) {
        ticketRepository.deleteById(ticketId);
    }
}
