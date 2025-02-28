package fontys.sem3.fanZone.logicLayer;

import fontys.sem3.fanZone.entityLayer.ticketDTO.CreateTicketRequest;
import fontys.sem3.fanZone.entityLayer.ticketDTO.CreateTicketResponse;

public interface CreateTicketUseCase {
    public CreateTicketResponse createTicket(CreateTicketRequest createTicketRequest);
}
