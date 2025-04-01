package fontys.sem3.fanZone.logicLayer.matchUseCase;

import fontys.sem3.fanZone.domain.matchDTO.CreateMatchRequest;
import fontys.sem3.fanZone.domain.matchDTO.CreateMatchResponse;

public interface CreateMatchUseCase {
    CreateMatchResponse createMatch(CreateMatchRequest request);
}
