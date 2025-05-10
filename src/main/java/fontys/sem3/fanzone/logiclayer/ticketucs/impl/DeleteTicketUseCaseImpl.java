package fontys.sem3.fanzone.logiclayer.ticketucs.impl;

import fontys.sem3.fanzone.logiclayer.ticketucs.DeleteTicketUseCase;
import fontys.sem3.fanzone.repository.TicketRepository;

import jakarta.transaction.Transactional;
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
