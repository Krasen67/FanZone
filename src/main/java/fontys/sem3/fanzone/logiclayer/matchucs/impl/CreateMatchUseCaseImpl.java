package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchResponse;
import fontys.sem3.fanzone.logiclayer.matchucs.CreateMatchUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@AllArgsConstructor
public class CreateMatchUseCaseImpl implements CreateMatchUseCase {

    private MatchRepository matchRepository;

    @Transactional
    @Override
    public CreateMatchResponse createMatch(CreateMatchRequest request) {
        MatchEntity matchEntity=saveMatch(request);

        return CreateMatchResponse.builder()
                .matchId(matchEntity.getId())
                .build();
    }


    private MatchEntity saveMatch(CreateMatchRequest request) {
        MatchEntity matchEntity=MatchEntity.builder()
                .awayTeamName(request.getAwayTeam().getName())
                .homeTeamName(request.getHomeTeam().getName())
                .date(request.getDate())
                .stadiumId(request.getStadium().getId())
                .build();

        matchRepository.save(matchEntity);

        return matchEntity;
    }
}
