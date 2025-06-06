package fontys.sem3.fanzone.logiclayer.satisitcsucs;

import fontys.sem3.fanzone.domain.statisticsdto.MatchSalesStatisticResponse;

import java.util.List;

public interface MatchSalesUseCase {
    List<MatchSalesStatisticResponse> getMostSoldOutMatches();
}
