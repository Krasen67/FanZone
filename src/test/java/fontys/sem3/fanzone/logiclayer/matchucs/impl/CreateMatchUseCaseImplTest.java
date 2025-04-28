package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.StadiumRepository;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Year;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateMatchUseCaseImplTest {
    @Mock
    private MatchRepository matchRepository;

    @Mock
    private TeamRepository teamRepository;

    @Mock
    private StadiumRepository stadiumRepository;

    @InjectMocks
    private CreateMatchUseCaseImpl createMatchUseCase;

    @Test
    public void CreateMatch(){
        StadiumEntity homeStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        StadiumEntity awayStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        CreateMatchRequest createMatchRequest=CreateMatchRequest.builder()
                .homeTeamId(1L)
                .awayTeamId(2L)
                .date(LocalDate.of(2020, 1, 1))
                .stadiumId(homeStadium.getId())
                .build();

        MatchEntity expectedMatchEntity = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        when(matchRepository.save(any(MatchEntity.class))).thenReturn(expectedMatchEntity);
        when(teamRepository.findById(1L)).thenReturn(Optional.of(homeTeamEntity));
        when(teamRepository.findById(2L)).thenReturn(Optional.of(awayTeamEntity));
        when(stadiumRepository.findById(1L)).thenReturn(Optional.of(homeStadium));

        createMatchUseCase.createMatch(createMatchRequest);

        verify(matchRepository).save(eq(expectedMatchEntity));
        verify(teamRepository).findById(eq(expectedMatchEntity.getHomeTeam().getId()));
        verify(teamRepository).findById(eq(expectedMatchEntity.getAwayTeam().getId()));
        verify(stadiumRepository).findById(expectedMatchEntity.getStadium().getId());
    }

}