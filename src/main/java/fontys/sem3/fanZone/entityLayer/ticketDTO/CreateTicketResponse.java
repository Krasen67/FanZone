package fontys.sem3.fanZone.entityLayer.ticketDTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateTicketResponse {
    private final long ticketId;
}
