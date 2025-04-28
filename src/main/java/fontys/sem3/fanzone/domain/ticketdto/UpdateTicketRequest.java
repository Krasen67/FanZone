package fontys.sem3.fanzone.domain.ticketdto;

import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTicketRequest {
    private long id;
    @NotNull
    @Positive
    private double price;
    @NotNull
    @Future
    private LocalDate date;
    @NotNull
    private TicketType ticketType;
}
