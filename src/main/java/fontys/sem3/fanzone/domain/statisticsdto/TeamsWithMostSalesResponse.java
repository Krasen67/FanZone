package fontys.sem3.fanzone.domain.statisticsdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class TeamsWithMostSalesResponse {
    private Long teamId;
    private Long ticketsSold;
}
