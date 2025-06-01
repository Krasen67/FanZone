package fontys.sem3.fanzone.logiclayer.orderucs.impl;

import fontys.sem3.fanzone.domain.orderdto.AddOrderItemRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderRequest;
import fontys.sem3.fanzone.domain.orderdto.AddOrderResponse;
import fontys.sem3.fanzone.domain.websocketsdto.NotificationMessage;
import fontys.sem3.fanzone.logiclayer.orderucs.AddOrderUseCase;
import fontys.sem3.fanzone.repository.*;
import fontys.sem3.fanzone.repository.entities.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class AddOrderUseCaseImpl implements AddOrderUseCase {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final SeatRepository seatRepository;
    private final CartRepository cartRepository;
    private final SimpMessagingTemplate messagingTemplate;


    @Transactional
    @Override
    public AddOrderResponse addOrder(AddOrderRequest request) {
        // Find the user
        UserEntity userEntity = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Create empty order entity first
        OrderEntity orderEntity = OrderEntity.builder()
                .user(userEntity)
                .orderTime(request.getDate())
                .build();

        // Save order to get ID
        OrderEntity savedOrder = orderRepository.save(orderEntity);

        // Create and save order items
        List<OrderItemEntity> orderItemEntities = new ArrayList<>();
        for (AddOrderItemRequest itemRequest : request.getOrderedItems()) {
            TicketEntity ticketEntity = ticketRepository.findById(itemRequest.getTicketId())
                    .orElseThrow(() -> new RuntimeException("Ticket not found"));

            SeatEntity seat = ticketEntity.getSeat();
            seat.setAvailable(false);
            seatRepository.save(seat);

            OrderItemEntity orderItem = OrderItemEntity.builder()
                    .ticket(ticketEntity)
                    .order(savedOrder)
                    .build();

            orderItemEntities.add(orderItem);

            //Removing items from cart
            cartRepository.deleteByUser_IdAndTicket_Id(userEntity.getId(), itemRequest.getTicketId());
        }

        orderItemRepository.saveAll(orderItemEntities);

        System.out.println("Sending message to user: " + userEntity.getUsername());

        NotificationMessage notification = NotificationMessage.builder()
                .to(userEntity.getUsername().trim())
                .text("You successfully purchased a ticket(s)!")
                .build();

        System.out.println("Sending to: /user/" + userEntity.getUsername().trim() + "/queue/private");

        messagingTemplate.convertAndSendToUser(userEntity.getUsername(), "/queue/private", notification);

        return AddOrderResponse.builder()
                .orderId(savedOrder.getId())
                .build();
    }
}
