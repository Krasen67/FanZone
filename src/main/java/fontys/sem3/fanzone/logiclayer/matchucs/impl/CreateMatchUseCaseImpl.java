package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchResponse;
import fontys.sem3.fanzone.logiclayer.matchucs.CreateMatchUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.StadiumRepository;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CreateMatchUseCaseImpl implements CreateMatchUseCase {

    private MatchRepository matchRepository;
    private TeamRepository teamRepository;
    private StadiumRepository stadiumRepository;

    @Transactional
    @Override
    public CreateMatchResponse createMatch(CreateMatchRequest request) {
        MatchEntity matchEntity=saveMatch(request);

        return CreateMatchResponse.builder()
                .matchId(matchEntity.getId())
                .build();
    }


    private MatchEntity saveMatch(CreateMatchRequest request) {
        Optional<TeamEntity> homeTeam=teamRepository.findById(request.getHomeTeamId());
        Optional<TeamEntity> awayTeam=teamRepository.findById(request.getAwayTeamId());
        Optional<StadiumEntity> stadium=stadiumRepository.findById(request.getStadiumId());

        MatchEntity matchEntity=MatchEntity.builder()
                .awayTeam(awayTeam.get())
                .homeTeam(homeTeam.get())
                .dateAndTime(request.getDateAndTime())
                .stadium(stadium.get())
                .build();

        matchRepository.save(matchEntity);

        return matchEntity;
    }
}
