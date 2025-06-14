package fontys.sem3.fanzone.logiclayer.statisticsucs.impl;

import fontys.sem3.fanzone.domain.statisticsdto.MatchSalesStatisticResponse;
import fontys.sem3.fanzone.logiclayer.statisticsucs.MatchSalesUseCase;
import fontys.sem3.fanzone.repository.OrderItemRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class MatchSalesUseCaseImpl implements MatchSalesUseCase {

    private OrderItemRepository orderItemRepository;

    @Override
    public List<MatchSalesStatisticResponse> getMostSoldOutMatches() {
        List<Object[]> results = orderItemRepository.findTopMatchSales(PageRequest.of(0, 3));

        List<MatchSalesStatisticResponse> responseList = new ArrayList<>();

        for (Object[] row : results) {
            Long matchId = (Long) row[0];
            Long ticketsSold = (Long) row[1];

            MatchSalesStatisticResponse response = MatchSalesStatisticResponse.builder()
                    .matchId(matchId)
                    .ticketsSold(ticketsSold)
                    .build();

            responseList.add(response);
        }

        return responseList;
    }
}
