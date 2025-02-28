package fontys.sem3.fanZone.entityLayer.ticketDTO;

import fontys.sem3.fanZone.entityLayer.TicketType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@AllArgsConstructor
@Builder
@Getter
public class CreateTicketRequest {
    @NotNull
    private double price;
    @NotNull
    private LocalDateTime dateAndTime;
    @NotNull
    private TicketType ticketType;
}
