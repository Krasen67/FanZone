package fontys.sem3.fanzone.domain.ticketdto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CreateTicketResponse {
    private List<Integer> ticketIds;
}
