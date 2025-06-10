package fontys.sem3.fanzone.domain.matchdto;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class GetMatchByTeamNameResponse {
    private List<Match> matches;
}
