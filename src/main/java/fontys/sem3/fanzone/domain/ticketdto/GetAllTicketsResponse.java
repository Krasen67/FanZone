package fontys.sem3.fanzone.domain.ticketdto;

import fontys.sem3.fanzone.domain.domainclasses.Ticket;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetAllTicketsResponse {
    private final List<Ticket> tickets;
}
