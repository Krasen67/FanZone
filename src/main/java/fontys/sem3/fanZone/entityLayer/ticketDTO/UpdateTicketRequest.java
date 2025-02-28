package fontys.sem3.fanZone.entityLayer.ticketDTO;

import fontys.sem3.fanZone.entityLayer.TicketType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTicketRequest {
    private long id;
    @NotNull
    private double price;
    @NotNull
    private LocalDateTime dateAndTime;
    @NotNull
    private TicketType ticketType;
}
