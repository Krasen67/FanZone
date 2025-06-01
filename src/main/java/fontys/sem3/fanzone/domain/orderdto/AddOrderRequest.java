package fontys.sem3.fanzone.domain.orderdto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddOrderRequest {
    private Long userId;
    private LocalDate date;
    private List<AddOrderItemRequest> orderedItems;
}
