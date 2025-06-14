package fontys.sem3.fanzone.logiclayer.statisticsucs.impl;

import fontys.sem3.fanzone.domain.statisticsdto.TeamsWithMostSalesResponse;
import fontys.sem3.fanzone.logiclayer.statisticsucs.GetMostPopularTeamsUseCase;
import fontys.sem3.fanzone.repository.OrderItemRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetMostPopularTeamsUseCaseImpl implements GetMostPopularTeamsUseCase {

    private final OrderItemRepository orderItemRepository;


    @Override
    public List<TeamsWithMostSalesResponse> getTeamsWhichSellTheMostTickets() {
        List<Object[]> results = orderItemRepository.findTopHomeTeamsByTicketSales(PageRequest.of(0, 5));

        List<TeamsWithMostSalesResponse> responseList = new ArrayList<>();

        for (Object[] row : results) {
            Long teamId = (Long) row[0];
            Long ticketsSold = (Long) row[1];

            TeamsWithMostSalesResponse response = TeamsWithMostSalesResponse.builder()
                    .teamId(teamId)
                    .ticketsSold(ticketsSold)
                    .build();

            responseList.add(response);
        }
        return responseList;
    }
}
