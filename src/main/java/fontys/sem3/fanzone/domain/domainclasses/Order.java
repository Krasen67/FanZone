package fontys.sem3.fanzone.domain.domainclasses;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
public class Order {
    private Long id;
    private User user;
    private LocalDateTime orderDate;
    private List<OrderItem> orderItems;
}
