package fontys.sem3.fanzone.logiclayer.ticketucs;

import fontys.sem3.fanzone.domain.domainclasses.Ticket;
import fontys.sem3.fanzone.domain.ticketdto.GetTicketBySeatIdResponse;

public interface GetTicketBySeatIdUseCase {
    GetTicketBySeatIdResponse getTicketBySeatId(Long seatId);
}
