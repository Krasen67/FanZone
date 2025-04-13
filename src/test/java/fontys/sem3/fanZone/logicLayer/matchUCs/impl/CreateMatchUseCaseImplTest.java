package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.StadiumDTO;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.domain.matchDTO.CreateMatchRequest;
import fontys.sem3.fanZone.logicLayer.matchUCs.CreateMatchUseCase;
import fontys.sem3.fanZone.repository.MatchRepository;
import fontys.sem3.fanZone.repository.TicketRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateMatchUseCaseImplTest {
    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private CreateMatchUseCaseImpl createMatchUseCase;

    @Test
    public void CreateMatch(){
        Stadium homeStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Stadium awayStadium = Stadium.builder()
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
                .stadium(awayStadium)
                .yearFormed(Year.of(1234))
                .logoURL("http/asd")
                .build();

        CreateMatchRequest createMatchRequest=CreateMatchRequest.builder()
                .homeTeam(homeTeam)
                .awayTeam(awayTeam)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        MatchEntity expectedMatchEntity = MatchEntity.builder()
                .awayTeamName(awayTeam.getName())
                .homeTeamName(homeTeam.getName())
                .date(LocalDate.of(2020, 1, 1))
                .stadiumId(1L)
                .build();

        when(matchRepository.save(any(MatchEntity.class))).thenReturn(expectedMatchEntity);

        createMatchUseCase.createMatch(createMatchRequest);

        verify(matchRepository).save(eq(expectedMatchEntity));
    }

}