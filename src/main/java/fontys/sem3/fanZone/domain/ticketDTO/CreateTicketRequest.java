package fontys.sem3.fanZone.domain.ticketDTO;

import fontys.sem3.fanZone.domain.TicketType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import javax.validation.constraints.Future;
import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.time.LocalDate;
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
    private LocalDate date;
    @NotNull
    private TicketType ticketType;
}
