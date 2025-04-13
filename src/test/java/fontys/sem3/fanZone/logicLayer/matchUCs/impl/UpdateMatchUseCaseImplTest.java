package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.domain.matchDTO.CreateMatchRequest;
import fontys.sem3.fanZone.domain.matchDTO.UpdateMatchRequest;
import fontys.sem3.fanZone.repository.MatchRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Year;
import java.util.Optional;

import static ch.qos.logback.classic.spi.ThrowableProxyVO.build;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateMatchUseCaseImplTest {
    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private UpdateMatchUseCaseImpl updateMatchUseCase;

    @Test
    public void testUpdateMatchUseCase() {
        Stadium homeStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Stadium awatStadium = Stadium.builder()
                .id(2L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Team homeTeam=Team.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(Year.of(1234))
                .logoURL("http/asd")
                .build();

        Team awayTeam=Team.builder()
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awatStadium)
                .yearFormed(Year.of(1234))
                .logoURL("http/asd")
                .build();


        MatchEntity expectedMatchEntity = MatchEntity.builder()
                .id(1L)
                .awayTeamName(awayTeam.getName())
                .homeTeamName(homeTeam.getName())
                .date(LocalDate.of(2020, 1, 1))
                .stadiumId(1)
                .build();

        Team updatedhomeTeam=Team.builder()
                .name("Ajax")
                .abbreviation("AJ")
                .stadium(homeStadium)
                .yearFormed(Year.of(1234))
                .logoURL("http/asd")
                .build();

        UpdateMatchRequest updateMatchRequest =UpdateMatchRequest.builder()
                .id(1L)
                .awayTeam(awayTeam)
                .homeTeam(updatedhomeTeam)
                .stadium(homeStadium)
                .date(LocalDate.of(2020, 1, 1))
                .build();

        when(matchRepository.findById(any(Long.class))).thenReturn(Optional.ofNullable(expectedMatchEntity));

        updateMatchUseCase.updateMatch(updateMatchRequest);

        assertEquals(updateMatchRequest.getHomeTeam().getName(), expectedMatchEntity.getHomeTeamName());

        verify(matchRepository).findById(eq(updateMatchRequest.getId()));
    }
}