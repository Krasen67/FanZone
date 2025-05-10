package fontys.sem3.fanzone.logiclayer.teamucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.League;
import fontys.sem3.fanzone.domain.teamdto.GetTeamByLeagueResponse;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetTeamsByLeagueUseCaseImplTest {

    @Mock
    private TeamRepository teamRepository;

    @InjectMocks
    private GetTeamsByLeagueUseCaseImpl getTeamsByLeagueUseCase;


    @Test
    public void getTeamByLeague_ReturnsMappedResponse_WhenTeamExists() {
        LeagueEntity league = LeagueEntity.builder()
                .id(1L)
                .leagueName("League")
                .build();

        StadiumEntity homeStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity teamEntity=TeamEntity.builder()
                .id(1L)
                .league(league)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        when(teamRepository.findByLeague_Id(any(Long.class))).thenReturn(List.of(teamEntity));

        GetTeamByLeagueResponse result = getTeamsByLeagueUseCase.getTeamsByLeague(league.getId());

        assertNotNull(result);
        assertEquals(result.getTeams().size(), 1);
        assertEquals(result.getTeams().get(0).getName(), teamEntity.getName());
        assertEquals(result.getTeams().get(0).getYearFormed(), teamEntity.getYearFormed());
        assertEquals(result.getTeams().get(0).getAbbreviation(), teamEntity.getAbbreviation());
        assertEquals(result.getTeams().get(0).getLogoURL(), teamEntity.getLogoURL());
        verify(teamRepository).findByLeague_Id(eq(teamEntity.getLeague().getId()));

    }

}