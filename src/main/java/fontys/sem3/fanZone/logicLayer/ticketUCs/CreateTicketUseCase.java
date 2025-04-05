package fontys.sem3.fanZone.logicLayer.ticketUCs;

import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketRequest;
import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketResponse;

public interface CreateTicketUseCase {
    public CreateTicketResponse createTicket(CreateTicketRequest createTicketRequest);
}
