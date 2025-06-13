package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.matchdto.GetMatchByIdResponse;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchByIdUseCase;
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetMatchByIdUseCaseImplTest {

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private GetMatchByIdUseCaseImpl getMatchByIdUseCase;

    @Test
    void getMatchByIdUseCase() {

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

        when(matchRepository.findById(any(Long.class))).thenReturn(Optional.ofNullable(matchEntity));

        GetMatchByIdResponse response = getMatchByIdUseCase.getMatchById(matchEntity.getId());

        assertNotNull(response);
        assertEquals(matchEntity.getId(), response.getMatch().getId());
        verify(matchRepository).findById(eq(matchEntity.getId()));
    }
}