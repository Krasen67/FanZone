package fontys.sem3.fanZone.repository.entities;

import fontys.sem3.fanZone.entityLayer.ticketDTO.TicketType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class TicketEntity {
    private long id;
    private double price;
    private LocalDateTime dateAndTime;
    private TicketType ticketType;
}
