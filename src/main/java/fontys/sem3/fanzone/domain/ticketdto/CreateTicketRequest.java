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
    @NotNull(message = "Price cannot be empty")
    @Positive(message = "Price cannot be a negative number")
    private double price;
    @NotNull(message = "Date and time cannot be empty")
    @Future(message = "Date must be in the future")
    private LocalDateTime dateTime;
    @NotNull(message = "Match cannot be empty")
    private Long matchId;
}
