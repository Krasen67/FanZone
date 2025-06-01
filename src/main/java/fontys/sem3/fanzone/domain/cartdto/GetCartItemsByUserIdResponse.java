package fontys.sem3.fanzone.domain.cartdto;

import fontys.sem3.fanzone.domain.domainclasses.CartItem;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetCartItemsByUserIdResponse {
    private List<CartItem> cartItems;
}
