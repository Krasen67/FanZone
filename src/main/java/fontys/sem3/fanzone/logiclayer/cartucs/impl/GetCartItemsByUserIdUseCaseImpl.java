package fontys.sem3.fanzone.logiclayer.cartucs.impl;

import fontys.sem3.fanzone.domain.cartdto.GetCartItemsByUserIdResponse;
import fontys.sem3.fanzone.domain.domainclasses.*;
import fontys.sem3.fanzone.logiclayer.cartucs.GetCartItemsByUserIdUseCase;
import fontys.sem3.fanzone.repository.CartRepository;
import fontys.sem3.fanzone.repository.entities.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetCartItemsByUserIdUseCaseImpl implements GetCartItemsByUserIdUseCase {

    private final CartRepository cartRepository;

    @Transactional
    @Override
    public GetCartItemsByUserIdResponse getCartItemsByUserId(Long userId) {
        return GetCartItemsByUserIdResponse.builder()
                .cartItems(convertToCartItems(cartRepository.findByUser_Id(userId)))
                .build();
    }

    private List<CartItem> convertToCartItems(List<CartItemEntity> cartItemEntities) {
        List<CartItem> cartItems = new ArrayList<>();

        for (CartItemEntity cartItemEntity : cartItemEntities) {
            CartItem cartItem = CartItem.builder()
                    .id(cartItemEntity.getId())
                    .ticket( convertTicket(cartItemEntity.getTicket())) //add later
                    .user(convertUser(cartItemEntity.getUser()))
                    .build();

            cartItems.add(cartItem);
        }

        return cartItems;
    }

    private User convertUser(UserEntity userEntity) {
        return User.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .password(userEntity.getPassword())
                .isActive(userEntity.isActive())
                .role(userEntity.getRole())
                .build();
    }

    private Ticket convertTicket(TicketEntity ticketEntity) {
        return Ticket.builder()
                .id(ticketEntity.getId())
                .price(ticketEntity.getPrice())
                .seat(convertSeat(ticketEntity.getSeat()))
                .dateTime(ticketEntity.getDateAndTime())
                .match(convertMatch(ticketEntity.getMatch()))
                .build();
    }
    private Seat convertSeat(SeatEntity seatEntity) {
        if (seatEntity == null) return null;

        return Seat.builder()
                .id(seatEntity.getId())
                .seatSection(seatEntity.getSeatSection())
                .label(seatEntity.getSeatLabel())
                .matchId(seatEntity.getMatch().getId())
                .build();
    }

    private Match convertMatch(MatchEntity matchEntity) {
        if (matchEntity == null) return null;

        return Match.builder()
                .id(matchEntity.getId())
                .homeTeam(convertTeam(matchEntity.getHomeTeam()))
                .awayTeam(convertTeam(matchEntity.getAwayTeam()))
                .stadium(convertStadium(matchEntity.getStadium()))
                .date(matchEntity.getDate())
                .build();
    }

    private Team convertTeam(TeamEntity teamEntity) {
        if (teamEntity == null) return null;

        return Team.builder()
                .id(teamEntity.getId())
                .name(teamEntity.getName())
                .logoURL(teamEntity.getLogoURL())
                .yearFormed(teamEntity.getYearFormed())
                .abbreviation(teamEntity.getAbbreviation())
                .stadium(convertStadium(teamEntity.getStadium()))
                .build();
    }

    private Stadium convertStadium(StadiumEntity stadiumEntity) {
        if (stadiumEntity == null) return null;

        return Stadium.builder()
                .id(stadiumEntity.getId())
                .name(stadiumEntity.getName())
                .location(stadiumEntity.getLocation())
                .capacity(stadiumEntity.getCapacity())
                .build();
    }

}
