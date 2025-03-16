package fontys.sem3.fanZone.domain;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class Ticket {
    private long id;
    private double price;
    private LocalDateTime dateAndTime;
    private TicketType ticketType;

}
