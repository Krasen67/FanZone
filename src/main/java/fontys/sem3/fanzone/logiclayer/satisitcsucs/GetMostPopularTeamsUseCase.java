package fontys.sem3.fanzone.logiclayer.satisitcsucs;

import fontys.sem3.fanzone.domain.statisticsdto.TeamsWithMostSalesResponse;

import java.util.List;

public interface GetMostPopularTeamsUseCase {
    List<TeamsWithMostSalesResponse> getTeamsWhichSellTheMostTickets();
}
