package fontys.sem3.fanzone.domain.teamdto;

import fontys.sem3.fanzone.domain.domainclasses.Team;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GetTeamByLeagueResponse {
    private List<Team> teams;
}
