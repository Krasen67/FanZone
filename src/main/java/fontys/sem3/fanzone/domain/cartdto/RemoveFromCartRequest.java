package fontys.sem3.fanzone.domain.cartdto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RemoveFromCartRequest {
    private Long ticketId;
}
