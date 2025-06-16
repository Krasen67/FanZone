package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.matchdto.GetFiveLastMatchesResponse;
import fontys.sem3.fanzone.logiclayer.converters.MatchConverter;
import fontys.sem3.fanzone.logiclayer.matchucs.GetFiveLastAddedMatchesUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetFiveLastAddedMatchesUseCaseImpl implements GetFiveLastAddedMatchesUseCase {

    private MatchRepository matchRepository;
    private MatchConverter matchConverter;

    @Override
    public GetFiveLastMatchesResponse getFiveLastMatches() {
        List<MatchEntity> matchEntities = matchRepository.findTop5UpcomingMatchesWithAvailableSeats();

        return GetFiveLastMatchesResponse.builder()
                .matches(matchConverter.convertMatches(matchEntities))
                .build();
    }
}
