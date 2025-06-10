package fontys.sem3.fanzone.logiclayer.matchucs;

import fontys.sem3.fanzone.domain.matchdto.GetMatchByIdResponse;

public interface GetMatchByIdUseCase {
    GetMatchByIdResponse getMatchById(Long id);
}
