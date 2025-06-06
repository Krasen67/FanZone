package fontys.sem3.fanzone.domain.statisticsdto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class MatchSalesStatisticResponse {
    private Long matchId;
    private Long ticketsSold;
}
