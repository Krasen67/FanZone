package fontys.sem3.fanzone.logiclayer.ticketucs;

import fontys.sem3.fanzone.domain.matchdto.GetMatchByIdResponse;
import fontys.sem3.fanzone.repository.entities.MatchEntity;

public interface GetMatchByIdUseCase {
    GetMatchByIdResponse getMatchById(Long id);
}
