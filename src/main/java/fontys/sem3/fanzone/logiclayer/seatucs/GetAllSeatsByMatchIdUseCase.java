package fontys.sem3.fanzone.logiclayer.seatucs;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.seatdto.GetAllSeatsByMatchIdResponse;

public interface GetAllSeatsByMatchIdUseCase {
    GetAllSeatsByMatchIdResponse getAllSeatsByMatchId(Long matchId);
}
