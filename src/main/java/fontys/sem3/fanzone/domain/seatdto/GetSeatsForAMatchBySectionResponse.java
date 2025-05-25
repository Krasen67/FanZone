package fontys.sem3.fanzone.domain.seatdto;

import fontys.sem3.fanzone.domain.domainclasses.Seat;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetSeatsForAMatchBySectionResponse {
    private List<Seat> seats;
}
