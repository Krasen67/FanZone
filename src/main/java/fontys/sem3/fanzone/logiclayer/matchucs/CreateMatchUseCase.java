package fontys.sem3.fanzone.logiclayer.matchucs;

import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchResponse;

public interface CreateMatchUseCase {
    CreateMatchResponse createMatch(CreateMatchRequest request);
}
