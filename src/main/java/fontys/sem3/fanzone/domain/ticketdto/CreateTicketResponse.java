package fontys.sem3.fanzone.domain.ticketdto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateTicketResponse {
    private final long ticketId;
}
