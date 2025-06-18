package fontys.sem3.fanzone.logiclayer.cartucs.impl;

import fontys.sem3.fanzone.domain.cartdto.AddToCartRequest;
import fontys.sem3.fanzone.domain.cartdto.AddToCartResponse;
import fontys.sem3.fanzone.exceptions.ItemAlreadyInCart;
import fontys.sem3.fanzone.logiclayer.cartucs.AddToCartUseCase;
import fontys.sem3.fanzone.repository.CartRepository;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.*;
import jakarta.persistence.EntityNotFoundException;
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
    public AddToCartResponse addItemToCart(AddToCartRequest request,Long userId) {

        if(cartRepository.existsByUser_IdAndTicket_Id(userId, request.getTicketId())) {

            TicketEntity ticket = ticketRepository.findById(request.getTicketId())
                    .orElseThrow(() -> new EntityNotFoundException("Ticket not found"));

            SeatEntity seat = ticket.getSeat();
            MatchEntity match = ticket.getMatch();

            throw new ItemAlreadyInCart(
                    String.format("Seat %s for %s vs %s is already in your cart",
                            seat.getSeatLabel(),
                            match.getHomeTeam().getName(),
                            match.getAwayTeam().getName())
            );
        }


       CartItemEntity savedCartItem = cartRepository.save(convertToCartEntity(request,userId));

       return AddToCartResponse.builder()
               .cartItemId(savedCartItem.getId())
               .build();
    }

    private CartItemEntity convertToCartEntity(AddToCartRequest cartRequest,Long userId) {
        Optional<UserEntity> userEntity = userRepository.findById(userId);
        Optional<TicketEntity> ticketEntity = ticketRepository.findById(cartRequest.getTicketId());

        return CartItemEntity.builder()
                .ticket(ticketEntity.get())
                .user(userEntity.get())
                .build();
    }
}
