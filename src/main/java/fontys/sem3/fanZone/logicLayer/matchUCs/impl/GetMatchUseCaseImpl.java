package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.Match;
import fontys.sem3.fanZone.domain.matchDTO.GetAllMatchesResponse;
import fontys.sem3.fanZone.logicLayer.matchUCs.GetMatchUseCase;
import fontys.sem3.fanZone.repository.MatchDBManager;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetMatchUseCaseImpl implements GetMatchUseCase {
    private MatchDBManager dbManager;


    @Override
    public GetAllMatchesResponse getAllMatches() {
        List<MatchEntity> matchEntities = dbManager.getAllMatches();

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
                    .awayTeam(matchEntity.getAwayTeam())
                    .homeTeam(matchEntity.getHomeTeam())
                    .date(matchEntity.getDate())
                    .stadium(matchEntity.getStadium())
                    .build();

            convertedMatches.add(match);
        }

        return convertedMatches;
    }
}
