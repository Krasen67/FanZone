package fontys.sem3.fanzone.domain.domainclasses;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Seat {
    private Long id;
    private String label;
    private SeatSection seatSection;
    private boolean isAvailable;
    private Long matchId;
}
