package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.JsonDataDTO;
import fontys.sem3.fanZone.domain.Match;
import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.domain.matchDTO.GetAllMatchesResponse;
import fontys.sem3.fanZone.logicLayer.matchUCs.GetMatchUseCase;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiService;
import fontys.sem3.fanZone.repository.MatchDBManager;
import fontys.sem3.fanZone.repository.MatchRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import static ch.qos.logback.classic.spi.ThrowableProxyVO.build;

@Service
@AllArgsConstructor
public class GetMatchUseCaseImpl implements GetMatchUseCase {
    private MatchRepository matchRepository;
    private SportApiService sportApiService;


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
                    .awayTeam(getTeamDetails(matchEntity.getAwayTeamName()))
                    .homeTeam(getTeamDetails(matchEntity.getHomeTeamName()))
                    .date(matchEntity.getDate())
                    .stadium(getTeamDetails(matchEntity.getHomeTeamName()).getStadium())
                    .build();

            convertedMatches.add(match);
        }

        return convertedMatches;
    }

    private Team getTeamDetails(String teamName){
       JsonDataDTO jsonDataDTO=sportApiService.fetchTeamByName(teamName);

       Stadium stadium= Stadium.builder()
               .id(jsonDataDTO.getStadiumId())
               .name(jsonDataDTO.getName())
               .location(jsonDataDTO.getLocation())
               .capacity(jsonDataDTO.getCapacity())
               .build();

       Team team=Team.builder()
               .name(jsonDataDTO.getName())
               .abbreviation(jsonDataDTO.getAbbreviation())
               .stadium(stadium)
               .yearFormed(Year.parse(jsonDataDTO.getYearFormed()))
               .logoURL(jsonDataDTO.getLogoURL())
               .build();

       return team;
    }
}
