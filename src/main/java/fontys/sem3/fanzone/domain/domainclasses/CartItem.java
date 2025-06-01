package fontys.sem3.fanzone.domain.domainclasses;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CartItem {
    private Long id;
    private Ticket ticket;
    private User user;
}
