package fontys.sem3.fanZone.logicLayer.ticketImpl;

import fontys.sem3.fanZone.entityLayer.ticketDTO.UpdateTicketRequest;
import fontys.sem3.fanZone.logicLayer.UpdateTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateTicketUseCaseImpl implements UpdateTicketUseCase {
    private final TicketDBManager ticketDBManager;

    @Override
    public void updateTicket(UpdateTicketRequest request) {
        updateFields(request);
    }

    private void updateFields(UpdateTicketRequest request) {
        TicketEntity ticketEntity = ticketDBManager.getTicketById(request.getId());
        ticketEntity.setPrice(request.getPrice());
        ticketEntity.setTicketType(request.getTicketType());
        ticketEntity.setDateAndTime(request.getDateAndTime());
    }

}
