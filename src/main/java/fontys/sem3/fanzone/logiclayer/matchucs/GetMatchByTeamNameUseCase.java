package fontys.sem3.fanzone.logiclayer.matchucs;

import fontys.sem3.fanzone.domain.matchdto.GetMatchByTeamNameRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchByTeamNameResponse;

public interface GetMatchByTeamNameUseCase {
    GetMatchByTeamNameResponse getMatchByTeamName(GetMatchByTeamNameRequest request);
}
