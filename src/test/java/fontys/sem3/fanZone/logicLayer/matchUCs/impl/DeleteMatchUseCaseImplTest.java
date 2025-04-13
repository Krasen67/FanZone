package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.domain.matchDTO.CreateMatchRequest;
import fontys.sem3.fanZone.repository.MatchRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DeleteMatchUseCaseImplTest {

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private DeleteMatchUseCaseImpl deleteMatchUseCase;

    @Test
    public void DeleteMatch(){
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
                .awayTeamName(awayTeam.getName())
                .homeTeamName(homeTeam.getName())
                .date(LocalDate.of(2020, 1, 1))
                .stadiumId(1)
                .build();

        doNothing().when(matchRepository).deleteById(any(Long.class));

        deleteMatchUseCase.deleteMatch(expectedMatchEntity.getId());

        verify(matchRepository).deleteById(eq(expectedMatchEntity.getId()));

    }
}