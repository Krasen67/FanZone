package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.GetMatchByTeamNameRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchByTeamNameResponse;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetMatchByTeamNameUseCaseImplTest {

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private MatchConverter matchConverter;

    @InjectMocks
    private GetMatchByTeamNameUseCaseImpl getMatchByTeamNameUseCase;

    @Test
    void getMatchByTeamName() {
        GetMatchByTeamNameRequest request = GetMatchByTeamNameRequest.builder()
                .teamName("Barcelona")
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

        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());
        when(matchRepository.findByTeamName(any(String.class),any(Pageable.class))).thenReturn(new PageImpl<>(List.of(matchEntity)));
        when(matchConverter.convertMatches(anyList())).thenReturn(List.of(match));

        GetMatchByTeamNameResponse response = getMatchByTeamNameUseCase.getMatchByTeamName(request);

        assertNotNull(response);
        assertEquals(1, response.getMatches().size());
        assertEquals("Barcelona", response.getMatches().get(0).getHomeTeam().getName());

        verify(matchRepository).findByTeamName(eq(request.getTeamName()), eq(pageable));
        verify(matchConverter).convertMatches(eq(List.of(matchEntity)));
    }

    @Test
    void getMatchByTeamName_WhenEmpty() {
        GetMatchByTeamNameRequest request = GetMatchByTeamNameRequest.builder()
                .teamName("UnknownTeam")
                .page(0)
                .size(5)
                .build();

        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());

        // Simulate no matches found
        when(matchRepository.findByTeamName(eq(request.getTeamName()), eq(pageable)))
                .thenReturn(new PageImpl<>(List.of()));

        // Simulate converter returning an empty list
        when(matchConverter.convertMatches(List.of())).thenReturn(List.of());

        GetMatchByTeamNameResponse response = getMatchByTeamNameUseCase.getMatchByTeamName(request);

        // Assert the response is not null and contains an empty list
        assertNotNull(response);
        assertTrue(response.getMatches().isEmpty());

        verify(matchRepository).findByTeamName(eq(request.getTeamName()), eq(pageable));
        verify(matchConverter).convertMatches(eq(List.of()));
    }

}