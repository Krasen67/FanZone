package fontys.sem3.fanzone.logiclayer.teamucs.impl;

import fontys.sem3.fanzone.domain.teamdto.GetTeamByIdResponse;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetTeamByIdUseCaseImplTest {

    @Mock
    private TeamRepository teamRepository;

    @InjectMocks
    private GetTeamByIdUseCaseImpl getTeamByIdUseCase;

    @Test
    public void getTeamById_ReturnsMappedResponse_WhenTeamExists() {
        StadiumEntity homeStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity teamEntity=TeamEntity.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        when(teamRepository.findById(any(Long.class))).thenReturn(Optional.of(teamEntity));

        GetTeamByIdResponse result = getTeamByIdUseCase.getTeamById(teamEntity.getId());

        assertNotNull(result);
        assertEquals(teamEntity.getId(), result.getTeam().getId());
        assertEquals(teamEntity.getName(), result.getTeam().getName());
        assertEquals(teamEntity.getAbbreviation(), result.getTeam().getAbbreviation());
        assertEquals(teamEntity.getYearFormed(), result.getTeam().getYearFormed());
        assertEquals(teamEntity.getLogoURL(), result.getTeam().getLogoURL());
        verify(teamRepository).findById(eq(teamEntity.getId()));
    }

}