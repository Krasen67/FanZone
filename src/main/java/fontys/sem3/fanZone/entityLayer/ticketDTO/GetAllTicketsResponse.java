package fontys.sem3.fanZone.entityLayer.ticketDTO;

import fontys.sem3.fanZone.entityLayer.Ticket;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetAllTicketsResponse {
    private final List<Ticket> tickets;
}
