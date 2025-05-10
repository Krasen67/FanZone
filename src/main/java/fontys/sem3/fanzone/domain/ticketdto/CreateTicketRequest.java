package fontys.sem3.fanzone.domain.ticketdto;

import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;


import java.time.LocalDate;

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
