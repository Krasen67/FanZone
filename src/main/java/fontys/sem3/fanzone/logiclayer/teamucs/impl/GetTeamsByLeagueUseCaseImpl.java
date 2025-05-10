package fontys.sem3.fanzone.logiclayer.teamucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.teamdto.GetTeamByLeagueResponse;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamsByLeagueUseCase;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetTeamsByLeagueUseCaseImpl implements GetTeamsByLeagueUseCase {

    private TeamRepository teamRepository;

    @Transactional
    @Override
    public GetTeamByLeagueResponse getTeamsByLeague(Long leagueId) {
        List<TeamEntity> teamEntities= teamRepository.findByLeague_Id(leagueId);

        List<Team> teams = convertTeams(teamEntities);

        return GetTeamByLeagueResponse.builder()
                .teams(teams)
                .build();
    }

    private List<Team> convertTeams(List<TeamEntity> teamEntities) {
        List<Team> teams=new ArrayList<>();

        for (TeamEntity teamEntity : teamEntities) {

            Stadium stadium=Stadium.builder()
                    .id(teamEntity.getStadium().getId())
                    .name(teamEntity.getStadium().getName())
                    .location(teamEntity.getStadium().getLocation())
                    .capacity(teamEntity.getStadium().getCapacity())
                    .build();

            Team team=Team.builder()
                    .id(teamEntity.getId())
                    .name(teamEntity.getName())
                    .abbreviation(teamEntity.getAbbreviation())
                    .stadium(stadium)
                    .yearFormed(teamEntity.getYearFormed())
                    .logoURL(teamEntity.getLogoURL())
                    .build();

            teams.add(team);
        }
        return teams;
    }
}
