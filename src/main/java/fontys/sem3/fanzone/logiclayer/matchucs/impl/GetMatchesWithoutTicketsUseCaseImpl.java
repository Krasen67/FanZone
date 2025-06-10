package fontys.sem3.fanzone.logiclayer.matchucs.impl;


import fontys.sem3.fanzone.domain.matchdto.GetMatchesWithoutTicketsResponse;
import fontys.sem3.fanzone.logiclayer.converters.MatchConverter;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchesWithoutTicketsUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetMatchesWithoutTicketsUseCaseImpl implements GetMatchesWithoutTicketsUseCase {

    private MatchRepository matchRepository;
    private MatchConverter matchConverter;


    @Override
    public GetMatchesWithoutTicketsResponse getMatchesWithoutTicketsUseCase() {
        List<MatchEntity> matchEntities = matchRepository.findMatchesWithoutTickets();


        return GetMatchesWithoutTicketsResponse.builder()
                .matches(matchConverter.convertMatches(matchEntities))
                .build();
    }
}
