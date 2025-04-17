package fontys.sem3.fanzone.logiclayer.ticketucs;

import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketResponse;

public interface CreateTicketUseCase {
    public CreateTicketResponse createTicket(CreateTicketRequest createTicketRequest);
}
