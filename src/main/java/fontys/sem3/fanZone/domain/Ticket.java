package fontys.sem3.fanZone.domain;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
