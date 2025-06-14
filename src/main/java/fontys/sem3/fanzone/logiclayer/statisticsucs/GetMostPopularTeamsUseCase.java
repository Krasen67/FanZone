package fontys.sem3.fanzone.logiclayer.statisticsucs;

import fontys.sem3.fanzone.domain.statisticsdto.TeamsWithMostSalesResponse;

import java.util.List;

public interface GetMostPopularTeamsUseCase {
    List<TeamsWithMostSalesResponse> getTeamsWhichSellTheMostTickets();
}
