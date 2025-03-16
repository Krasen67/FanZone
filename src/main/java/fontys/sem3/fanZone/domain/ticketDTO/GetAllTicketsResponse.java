package fontys.sem3.fanZone.domain.ticketDTO;

import fontys.sem3.fanZone.domain.Ticket;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetAllTicketsResponse {
    private final List<Ticket> tickets;
}
