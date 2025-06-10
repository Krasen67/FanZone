package fontys.sem3.fanzone.logiclayer.matchucs;

import fontys.sem3.fanzone.domain.matchdto.GetMatchesByLeagueIdRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesByLeagueIdResponse;

public interface GetMatchesByLeagueIdUseCase {
    GetMatchesByLeagueIdResponse getMatchesByLeagueId(GetMatchesByLeagueIdRequest request);
}
