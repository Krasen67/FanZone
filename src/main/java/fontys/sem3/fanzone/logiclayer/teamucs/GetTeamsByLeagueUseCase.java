package fontys.sem3.fanzone.logiclayer.teamucs;

import fontys.sem3.fanzone.domain.teamdto.GetTeamByLeagueResponse;

public interface GetTeamsByLeagueUseCase {
    GetTeamByLeagueResponse getTeamsByLeague(Long leagueId);
}
