package fontys.sem3.fanzone.logiclayer.teamucs;

import fontys.sem3.fanzone.domain.teamdto.GetTeamByIdResponse;

public interface GetTeamByIdUseCase {
    GetTeamByIdResponse getTeamById(Long teamId);
}
