package fontys.sem3.fanzone.logiclayer.statisticsucs;

import fontys.sem3.fanzone.domain.statisticsdto.MatchSalesStatisticResponse;

import java.util.List;

public interface MatchSalesUseCase {
    List<MatchSalesStatisticResponse> getMostSoldOutMatches();
}
