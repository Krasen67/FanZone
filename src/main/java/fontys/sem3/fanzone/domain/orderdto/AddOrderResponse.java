package fontys.sem3.fanzone.domain.orderdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class AddOrderResponse {
    private Long orderId;
}
