package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.GetFiveLastMatchesResponse;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesWithoutTicketsResponse;
import fontys.sem3.fanzone.logiclayer.converters.MatchConverter;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetMatchesWithoutTicketsUseCaseImplTest {

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private MatchConverter matchConverter;

    @InjectMocks
    private GetMatchesWithoutTicketsUseCaseImpl getMatchesWithoutTicketsUseCase;

    @Test
    void getMatchesWithoutTickets() {
        StadiumEntity homeStadiumEntity = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        StadiumEntity awayStadiumEntity = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadiumEntity)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadiumEntity)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        MatchEntity matchEntity = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadiumEntity)
                .build();

        Stadium homeStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Stadium awayStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Team homeTeam=Team.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        Team awayTeam=Team.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        Match match= Match.builder()
                .awayTeam(awayTeam)
                .homeTeam(homeTeam)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        when(matchRepository.findMatchesWithoutTickets()).thenReturn(List.of(matchEntity));
        when(matchConverter.convertMatches(anyList())).thenReturn(List.of(match));

        GetMatchesWithoutTicketsResponse response = getMatchesWithoutTicketsUseCase.getMatchesWithoutTicketsUseCase();

        assertEquals(1, response.getMatches().size());
        assertEquals(match.getId(), response.getMatches().get(0).getId());
        assertEquals(match.getHomeTeam().getName(), response.getMatches().get(0).getHomeTeam().getName());
        assertEquals(match.getAwayTeam().getName(), response.getMatches().get(0).getAwayTeam().getName());
        assertEquals(match.getDate(), response.getMatches().get(0).getDate());

        verify(matchRepository).findMatchesWithoutTickets();
        verify(matchConverter).convertMatches(eq(List.of(matchEntity)));
    }

    @Test
    void getMatchesWithoutTickets_whenEmpty() {
        // Mock repository to return empty list
        when(matchRepository.findMatchesWithoutTickets()).thenReturn(List.of());

        // Mock converter to return empty list when called with empty list
        when(matchConverter.convertMatches(anyList())).thenReturn(List.of());

        // Call use case method
        GetMatchesWithoutTicketsResponse response = getMatchesWithoutTicketsUseCase.getMatchesWithoutTicketsUseCase();

        // Assert that the response has no matches
        assertEquals(0, response.getMatches().size());

        // Verify interactions
        verify(matchRepository).findMatchesWithoutTickets();
        verify(matchConverter).convertMatches(eq(List.of()));
    }
}