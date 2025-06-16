package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesWIthAvailableSeatsAndFutureDateRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesWIthAvailableSeatsAndFutureDateResponse;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetUpcomingMatchesWIthAvailableSeatsUseCaseImplTest {

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private MatchConverter matchConverter;

    @InjectMocks
    private GetUpcomingMatchesWIthAvailableSeatsUseCaseImpl getUpcomingMatchesWIthAvailableSeatsUseCase;

    @Test
    void setGetUpcomingMatchesWIthAvailableSeatsUseCase() {
        GetMatchesWIthAvailableSeatsAndFutureDateRequest request = GetMatchesWIthAvailableSeatsAndFutureDateRequest.builder()
                .page(0)
                .size(5)
                .build();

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
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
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
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .stadium(homeStadium)
                .build();

        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());
        when(matchRepository.findUpcomingMatchesWithAvailableSeats(any(Pageable.class))).thenReturn(new PageImpl<>(List.of(matchEntity)));
        when(matchConverter.convertMatches(anyList())).thenReturn(List.of(match));

        GetMatchesWIthAvailableSeatsAndFutureDateResponse response = getUpcomingMatchesWIthAvailableSeatsUseCase.getUpcomingMatchesWithAvailableSeats(request);

        assertNotNull(response);
        assertEquals(1, response.getMatches().size());
        assertEquals(match.getId(), response.getMatches().get(0).getId());

        verify(matchRepository).findUpcomingMatchesWithAvailableSeats(eq(pageable));
        verify(matchConverter).convertMatches(eq(List.of(matchEntity)));
    }

    @Test
    void setGetUpcomingMatchesWIthAvailableSeatsUseCase_WhenEmpty() {
        GetMatchesWIthAvailableSeatsAndFutureDateRequest request = GetMatchesWIthAvailableSeatsAndFutureDateRequest.builder()
                .page(0)
                .size(5)
                .build();

        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());

        // Simulate no matches found
        when(matchRepository.findUpcomingMatchesWithAvailableSeats(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of()));

        // Simulate converter returning an empty list
        when(matchConverter.convertMatches(List.of())).thenReturn(List.of());

        GetMatchesWIthAvailableSeatsAndFutureDateResponse response = getUpcomingMatchesWIthAvailableSeatsUseCase.getUpcomingMatchesWithAvailableSeats(request);

        // Assert the response is not null and contains an empty list
        assertNotNull(response);
        assertTrue(response.getMatches().isEmpty());

        verify(matchRepository).findUpcomingMatchesWithAvailableSeats(eq(pageable));
        verify(matchConverter).convertMatches(eq(List.of()));
    }
}