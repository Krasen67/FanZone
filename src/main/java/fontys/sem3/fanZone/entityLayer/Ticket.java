package fontys.sem3.fanZone.entityLayer;


import fontys.sem3.fanZone.entityLayer.ticketDTO.TicketType;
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
