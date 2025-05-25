package fontys.sem3.fanzone.logiclayer.seatucs;

import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.seatdto.GetSeatsForAMatchBySectionResponse;

public interface GetSeatsBySectionUseCase {
    GetSeatsForAMatchBySectionResponse getSeatsBySection(Long matchId, String section);
}
