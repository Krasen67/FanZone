package fontys.sem3.fanzone.domain.cartdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class RemoveFromCartRequest {
    private Long userId;
    private Long ticketId;
}
