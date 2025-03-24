package fontys.sem3.fanZone.repository.entities;

import fontys.sem3.fanZone.domain.TicketType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Data
public class TicketEntity {
    private long id;
    private double price;
    private LocalDate date;
    private TicketType ticketType;
}
