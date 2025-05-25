package fontys.sem3.fanzone.domain.domainclasses;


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
    private LocalDateTime dateTime;
    private Seat seat;
    private Match match;
}
