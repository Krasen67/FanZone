package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.Match;
import fontys.sem3.fanZone.domain.matchDTO.GetAllMatchesResponse;
import fontys.sem3.fanZone.logicLayer.converter.GetTeamByName;
import fontys.sem3.fanZone.logicLayer.matchUCs.GetMatchUseCase;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiUseCaseImplementation;
import fontys.sem3.fanZone.repository.MatchRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetMatchUseCaseImpl implements GetMatchUseCase {
    private MatchRepository matchRepository;
    private SportApiUseCaseImplementation sportApiUseCaseImplementation;
    private GetTeamByName getTeamByName;


    @Transactional
    @Override
    public GetAllMatchesResponse getAllMatches() {
        List<MatchEntity> matchEntities = matchRepository.findAll();

        List<Match> matches =convertMatches(matchEntities);

        return GetAllMatchesResponse.builder()
                .allMatches(matches)
                .build();
    }

    private List<Match> convertMatches(List<MatchEntity> matches){
        List<Match> convertedMatches = new ArrayList<>();

        for (MatchEntity matchEntity : matches) {
            Match match=Match.builder()
                    .id(matchEntity.getId())
                    .awayTeam(getTeamByName.teamConverter(matchEntity.getAwayTeamName()))
                    .homeTeam(getTeamByName.teamConverter(matchEntity.getHomeTeamName()))
                    .date(matchEntity.getDate())
                    .stadium(getTeamByName.teamConverter(matchEntity.getHomeTeamName()).getStadium())
                    .build();

            convertedMatches.add(match);
        }

        return convertedMatches;
    }
}
