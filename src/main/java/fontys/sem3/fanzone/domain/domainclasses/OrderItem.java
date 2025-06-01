package fontys.sem3.fanzone.domain.domainclasses;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class OrderItem {
    private Long ticketId;
}
