package fontys.sem3.fanzone.logiclayer.cartucs;

import fontys.sem3.fanzone.domain.cartdto.GetCartItemsByUserIdResponse;

public interface GetCartItemsByUserIdUseCase {
    GetCartItemsByUserIdResponse getCartItemsByUserId(Long userId);
}
