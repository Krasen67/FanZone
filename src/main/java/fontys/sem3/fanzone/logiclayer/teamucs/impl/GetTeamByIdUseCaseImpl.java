package fontys.sem3.fanzone.logiclayer.teamucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.teamdto.GetTeamByIdResponse;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamByIdUseCase;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class GetTeamByIdUseCaseImpl implements GetTeamByIdUseCase {
    private final TeamRepository teamRepository;

    @Transactional
    @Override
    public GetTeamByIdResponse getTeamById(Long teamId) {
       Optional<TeamEntity> teamEntity=teamRepository.findById(teamId);

       return GetTeamByIdResponse.builder()
               .team(convertTeam(teamEntity.get()))
               .build();
    }

    private Team convertTeam(TeamEntity teamEntity) {
        Stadium stadium=Stadium.builder()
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
                .yearFormed(teamEntity.getYearFormed())
                .logoURL(teamEntity.getLogoURL())
                .build();
    }
}
