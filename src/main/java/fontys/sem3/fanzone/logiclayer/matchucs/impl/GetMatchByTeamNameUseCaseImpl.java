package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.matchdto.GetMatchByTeamNameRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchByTeamNameResponse;
import fontys.sem3.fanzone.logiclayer.converters.MatchConverter;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchByTeamNameUseCase;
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
public class GetMatchByTeamNameUseCaseImpl implements GetMatchByTeamNameUseCase {

    private MatchRepository matchRepository;
    private MatchConverter matchConverter;


    @Override
    public GetMatchByTeamNameResponse getMatchByTeamName(GetMatchByTeamNameRequest request) {
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());
        Page<MatchEntity> matchEntities = matchRepository.findByTeamName(request.getTeamName(),pageable);

        List<Match> matches = matchConverter.convertMatches(matchEntities.getContent());

        return GetMatchByTeamNameResponse.builder()
                .matches(matches)
                .build();
    }
}
