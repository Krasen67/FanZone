package fontys.sem3.fanzone.domain.ticketdto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;



import java.time.LocalDateTime;

@AllArgsConstructor
@Builder
@Getter
public class CreateTicketRequest {
    @NotNull
    @Positive
    private double price;
    @NotNull
    @Future
    private LocalDateTime dateTime;
    @NotNull
    private Long matchId;
}
