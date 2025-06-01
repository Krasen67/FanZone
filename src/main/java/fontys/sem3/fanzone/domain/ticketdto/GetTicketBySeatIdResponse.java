package fontys.sem3.fanzone.domain.ticketdto;

import fontys.sem3.fanzone.domain.domainclasses.Ticket;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class GetTicketBySeatIdResponse {
    private final Ticket ticket;
}
