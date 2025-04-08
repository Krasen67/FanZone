package fontys.sem3.fanZone.logicLayer.ticketUCs.impl;

import fontys.sem3.fanZone.domain.ticketDTO.UpdateTicketRequest;
import fontys.sem3.fanZone.logicLayer.ticketUCs.UpdateTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.TicketRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import javax.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UpdateTicketUseCaseImpl implements UpdateTicketUseCase {
    private final TicketRepository ticketRepository;

    @Transactional
    @Override
    public void updateTicket(UpdateTicketRequest request) {
        updateFields(request);
    }

    private void updateFields(UpdateTicketRequest request) {
        Optional<TicketEntity> optionalTicket = ticketRepository.findById(request.getId());

        if (optionalTicket.isPresent()) {
            TicketEntity ticketEntity = optionalTicket.get();

            ticketEntity.setPrice(request.getPrice());
            ticketEntity.setDate(request.getDate());
            ticketEntity.setTicketType(request.getTicketType());

            // No need to call save explicitly due to @Transactional
        } else {
            throw new RuntimeException("Ticket with ID " + request.getId() + " not found.");
        }
    }

}
