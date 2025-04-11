package fontys.sem3.fanZone.logicLayer.converter;

import fontys.sem3.fanZone.domain.JsonDataDTO;
import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiUseCase;
import org.springframework.stereotype.Component;

import java.time.Year;

@Component
public class GetTeamByName {
    private SportApiUseCase sportApiUseCase;

    public Team teamConverter(String teamName) {
        JsonDataDTO jsonDataDTO= sportApiUseCase.fetchTeamByName(teamName);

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
