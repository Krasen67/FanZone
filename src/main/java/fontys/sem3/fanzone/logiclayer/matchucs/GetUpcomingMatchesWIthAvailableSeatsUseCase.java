package fontys.sem3.fanzone.logiclayer.matchucs;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesWIthAvailableSeatsAndFutureDateRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesWIthAvailableSeatsAndFutureDateResponse;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import org.springframework.data.domain.Page;

import java.util.List;

public interface GetUpcomingMatchesWIthAvailableSeatsUseCase {
    GetMatchesWIthAvailableSeatsAndFutureDateResponse getUpcomingMatchesWithAvailableSeats(GetMatchesWIthAvailableSeatsAndFutureDateRequest request);
}
