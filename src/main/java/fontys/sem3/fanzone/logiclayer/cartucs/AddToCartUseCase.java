package fontys.sem3.fanzone.logiclayer.cartucs;

import fontys.sem3.fanzone.domain.cartdto.AddToCartRequest;
import fontys.sem3.fanzone.domain.cartdto.AddToCartResponse;

public interface AddToCartUseCase {
    AddToCartResponse addItemToCart(AddToCartRequest request,Long userId);
}
