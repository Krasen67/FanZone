package fontys.sem3.fanzone.logiclayer.cartucs.impl;

import fontys.sem3.fanzone.domain.cartdto.RemoveFromCartRequest;
import fontys.sem3.fanzone.logiclayer.cartucs.RemoveItemFromCartUseCase;
import fontys.sem3.fanzone.repository.CartRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RemoveItemFromCartUseCaseImpl implements RemoveItemFromCartUseCase {

    private CartRepository cartRepository;

    @Transactional
    @Override
    public void removeItemFromCart(RemoveFromCartRequest request) {
        cartRepository.deleteByUser_IdAndTicket_Id(request.getUserId(), request.getTicketId());
    }
}
