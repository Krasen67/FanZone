package fontys.sem3.fanzone.logiclayer.cartucs;

import fontys.sem3.fanzone.domain.cartdto.RemoveFromCartRequest;

public interface RemoveItemFromCartUseCase {
    void removeItemFromCart(RemoveFromCartRequest request,Long userId);
}
