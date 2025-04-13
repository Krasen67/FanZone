package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.Match;
import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.domain.matchDTO.GetAllMatchesResponse;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiUseCase;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiUseCaseImplementation;
import fontys.sem3.fanZone.repository.MatchRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import fontys.sem3.fanZone.domain.JsonDataDTO;


import java.time.LocalDate;
import java.time.Year;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetMatchUseCaseImplTest {

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private SportApiUseCaseImplementation sportApiUseCaseImplementation;

    @InjectMocks
    private GetMatchUseCaseImpl getMatchUseCase;

    @Test
    public void getAllMatches() {
        // Mock data
        Stadium homeStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Stadium awayStadium = Stadium.builder()
                .id(2L)
                .name("Stadium")
                .location("Paris")
                .capacity(5678)
                .build();

        Team homeTeam = Team.builder()
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(Year.of(1899))
                .logoURL("http://logo.com/barcelona")
                .build();

        Team awayTeam = Team.builder()
                .name("PSV Eindhoven")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(Year.of(1913))
                .logoURL("http://logo.com/psv")
                .build();

        MatchEntity matchEntity1 = MatchEntity.builder()
                .id(1L)
                .awayTeamName("PSV Eindhoven")
                .homeTeamName("Barcelona")
                .date(LocalDate.of(2020, 5, 10))
                .stadiumId(1)
                .build();

        MatchEntity matchEntity2 = MatchEntity.builder()
                .id(2L)
                .awayTeamName("Barcelona")
                .homeTeamName("PSV Eindhoven")
                .date(LocalDate.of(2020, 5, 17))
                .stadiumId(2)
                .build();

        // Mock the matchRepository.findAll() method
        when(matchRepository.findAll()).thenReturn(List.of(matchEntity1, matchEntity2));

        when(sportApiUseCaseImplementation.fetchTeamByName("Barcelona")).thenReturn(
                JsonDataDTO.builder()
                        .stadiumName("Camp Nou")
                        .stadiumId(1L)
                        .location("Barcelona")
                        .capacity(99354)
                        .name("Barcelona")
                        .abbreviation("BAR")
                        .yearFormed("1899")
                        .logoURL("http://logo.com/barcelona")
                        .build()
        );

        when(sportApiUseCaseImplementation.fetchTeamByName("PSV Eindhoven")).thenReturn(
                JsonDataDTO.builder()
                        .stadiumName("Philips Stadion")
                        .stadiumId(2L)
                        .location("Eindhoven")
                        .capacity(35000)
                        .name("PSV Eindhoven")
                        .abbreviation("PSV")
                        .yearFormed("1913")
                        .logoURL("http://logo.com/psv")
                        .build()
        );

        // Perform the test
        GetAllMatchesResponse expectedResult = getMatchUseCase.getAllMatches();

        // Expected result based on the above mock setup
        Match match1 = Match.builder()
                .id(1L)
                .awayTeam(awayTeam)
                .homeTeam(homeTeam)
                .date(LocalDate.of(2020, 5, 10))
                .stadium(homeStadium)
                .build();

        Match match2 = Match.builder()
                .id(2L)
                .awayTeam(homeTeam)
                .homeTeam(awayTeam)
                .date(LocalDate.of(2020, 5, 17))
                .stadium(awayStadium)
                .build();

        GetAllMatchesResponse actualResult = GetAllMatchesResponse.builder()
                .allMatches(List.of(match1, match2))
                .build();

        // Assertions to verify that the result is as expected
        assertNotNull(expectedResult);
        assertEquals(2, expectedResult.getAllMatches().size());
        verify(matchRepository).findAll();
        verify(sportApiUseCaseImplementation, atLeastOnce()).fetchTeamByName(anyString());
    }
}