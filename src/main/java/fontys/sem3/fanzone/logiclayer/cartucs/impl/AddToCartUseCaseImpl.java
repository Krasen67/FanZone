package fontys.sem3.fanzone.logiclayer.cartucs.impl;

import fontys.sem3.fanzone.domain.cartdto.AddToCartRequest;
import fontys.sem3.fanzone.domain.cartdto.AddToCartResponse;
import fontys.sem3.fanzone.logiclayer.cartucs.AddToCartUseCase;
import fontys.sem3.fanzone.repository.CartRepository;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.CartItemEntity;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AddToCartUseCaseImpl implements AddToCartUseCase {

    private final CartRepository cartRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;


    @Transactional
    @Override
    public AddToCartResponse addItemToCart(AddToCartRequest request) {
       CartItemEntity savedCartItem = cartRepository.save(convertToCartEntity(request));

       return AddToCartResponse.builder()
               .cartItemId(savedCartItem.getId())
               .build();
    }

    private CartItemEntity convertToCartEntity(AddToCartRequest cartRequest) {
        Optional<UserEntity> userEntity = userRepository.findById(cartRequest.getUserId());
        Optional<TicketEntity> ticketEntity = ticketRepository.findById(cartRequest.getTicketId());

        return CartItemEntity.builder()
                .ticket(ticketEntity.get())
                .user(userEntity.get())
                .build();
    }
}
