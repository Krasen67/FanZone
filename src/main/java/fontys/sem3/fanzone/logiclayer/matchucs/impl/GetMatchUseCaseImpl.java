package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.GetAllMatchesResponse;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.StadiumRepository;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetMatchUseCaseImpl implements GetMatchUseCase {
    private MatchRepository matchRepository;
    private TeamRepository teamRepository;
    private StadiumRepository stadiumRepository;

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
            Stadium stadium=Stadium.builder()
                    .id(matchEntity.getStadium().getId())
                    .name(matchEntity.getStadium().getName())
                    .location(matchEntity.getStadium().getLocation())
                    .capacity(matchEntity.getStadium().getCapacity())
                    .build();

            Match match=Match.builder()
                    .id(matchEntity.getId())
                    .awayTeam(convertTeam(matchEntity.getAwayTeam()))
                    .homeTeam(convertTeam(matchEntity.getHomeTeam()))
                    .date(matchEntity.getDate())
                    .stadium(convertTeam(matchEntity.getHomeTeam()).getStadium())
                    .build();

            convertedMatches.add(match);
        }

        return convertedMatches;
    }

    private Team convertTeam(TeamEntity teamEntity) {

        Stadium stadium= Stadium.builder()
                .id(teamEntity.getStadium().getId())
                .name(teamEntity.getStadium().getName())
                .location(teamEntity.getStadium().getLocation())
                .capacity(teamEntity.getStadium().getCapacity())
                .build();

        Team team =Team.builder()
                .id(teamEntity.getId())
                .name(teamEntity.getName())
                .abbreviation(teamEntity.getAbbreviation())
                .stadium(stadium)
                .yearFormed((teamEntity.getYearFormed()))
                .logoURL(teamEntity.getLogoURL())
                .build();

        return team;
    }
}
