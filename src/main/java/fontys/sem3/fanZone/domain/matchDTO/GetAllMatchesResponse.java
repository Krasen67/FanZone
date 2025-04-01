package fontys.sem3.fanZone.domain.matchDTO;

import fontys.sem3.fanZone.domain.Match;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GetAllMatchesResponse {
    private final List<Match> allMatches;
}
