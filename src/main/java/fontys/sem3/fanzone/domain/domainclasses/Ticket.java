package fontys.sem3.fanzone.domain.domainclasses;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class Ticket {
    private long id;
    private double price;
    private LocalDate date;
    private TicketType ticketType;

}
