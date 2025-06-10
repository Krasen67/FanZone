package fontys.sem3.fanzone.logiclayer.matchucs.impl;


import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesByLeagueIdRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesByLeagueIdResponse;
import fontys.sem3.fanzone.logiclayer.converters.MatchConverter;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchesByLeagueIdUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetMatchesByLeagueIdUseCaseImpl implements GetMatchesByLeagueIdUseCase {

    private MatchRepository matchRepository;
    private MatchConverter matchConverter;


    @Override
    public GetMatchesByLeagueIdResponse getMatchesByLeagueId(GetMatchesByLeagueIdRequest request) {
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());
        Page<MatchEntity> matchEntities = matchRepository.findByLeagueId(request.getLeagueId(),pageable);

        List<Match> matches = matchConverter.convertMatches(matchEntities.getContent());

        return GetMatchesByLeagueIdResponse.builder()
                .matches(matches)
                .build();
    }
}
