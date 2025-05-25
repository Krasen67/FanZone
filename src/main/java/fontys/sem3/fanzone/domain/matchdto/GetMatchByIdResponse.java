package fontys.sem3.fanzone.domain.matchdto;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class GetMatchByIdResponse {
    private Match match;
}
