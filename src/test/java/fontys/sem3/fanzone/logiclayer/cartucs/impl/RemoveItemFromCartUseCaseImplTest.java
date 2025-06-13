package fontys.sem3.fanzone.logiclayer.cartucs.impl;

import fontys.sem3.fanzone.domain.cartdto.RemoveFromCartRequest;
import fontys.sem3.fanzone.logiclayer.cartucs.RemoveItemFromCartUseCase;
import fontys.sem3.fanzone.repository.CartRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RemoveItemFromCartUseCaseImplTest {

    @Mock
    private CartRepository cartRepository;

    @InjectMocks
    private RemoveItemFromCartUseCaseImpl removeItemFromCartUseCase;

    @Test
    void removeItemFromCartUseCase() {
        RemoveFromCartRequest request = RemoveFromCartRequest.builder()
                .ticketId(1L)
                .userId(1L)
                .build();

        removeItemFromCartUseCase.removeItemFromCart(request);

        verify(cartRepository).deleteByUser_IdAndTicket_Id(
                request.getUserId(),
                request.getTicketId()
        );
    }
}