package fontys.sem3.fanzone.logiclayer.converters;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MatchConverter {

    public List<Match> convertMatches(List<MatchEntity> matches){
        List<Match> convertedMatches = new ArrayList<>();

        for (MatchEntity matchEntity : matches) {
            Match match=Match.builder()
                    .id(matchEntity.getId())
                    .awayTeam(convertTeam(matchEntity.getAwayTeam()))
                    .homeTeam(convertTeam(matchEntity.getHomeTeam()))
                    .dateAndTime(matchEntity.getDateAndTime())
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

        return Team.builder()
                .id(teamEntity.getId())
                .name(teamEntity.getName())
                .abbreviation(teamEntity.getAbbreviation())
                .stadium(stadium)
                .yearFormed((teamEntity.getYearFormed()))
                .logoURL(teamEntity.getLogoURL())
                .build();
    }
}
