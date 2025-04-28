package fontys.sem3.fanzone.domain.leaguedto;

import fontys.sem3.fanzone.domain.domainclasses.League;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GetAllLeaguesResponse {
    private List<League> leagues;
}
