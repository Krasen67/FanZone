package fontys.sem3.fanzone.domain.teamdto;

import fontys.sem3.fanzone.domain.domainclasses.Team;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class GetTeamByIdResponse {
    private Team team;
}
