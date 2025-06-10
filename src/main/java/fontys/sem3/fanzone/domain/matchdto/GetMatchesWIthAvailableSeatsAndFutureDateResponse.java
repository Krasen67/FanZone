package fontys.sem3.fanzone.domain.matchdto;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetMatchesWIthAvailableSeatsAndFutureDateResponse {
    List<Match> matches;
    private int currentPage;
    private int totalItems;
    private int totalPages;

}
