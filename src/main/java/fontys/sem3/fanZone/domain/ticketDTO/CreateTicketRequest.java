package fontys.sem3.fanZone.domain.ticketDTO;

import fontys.sem3.fanZone.domain.TicketType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Builder
@Getter
public class CreateTicketRequest {
    @NotNull
    private double price;
    @NotNull
    private LocalDate date;
    @NotNull
    private TicketType ticketType;
}
