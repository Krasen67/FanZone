package fontys.sem3.fanzone.domain.matchdto;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GetAllMatchesResponse {
    private final List<Match> allMatches;
}
