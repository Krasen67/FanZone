package fontys.sem3.fanzone.domain.cartdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class AddToCartRequest {
    private Long ticketId;
    private Long userId;
}
