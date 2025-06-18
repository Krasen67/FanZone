package fontys.sem3.fanzone.logiclayer.orderucs;

import fontys.sem3.fanzone.domain.orderdto.AddOrderRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderResponse;

public interface AddOrderUseCase {
    AddOrderResponse addOrder(Long userId,AddOrderRequest request);
}
