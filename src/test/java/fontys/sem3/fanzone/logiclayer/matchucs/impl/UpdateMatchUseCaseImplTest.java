package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.UpdateMatchRequest;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateMatchUseCaseImplTest {
//    @Mock
//    private MatchRepository matchRepository;
//
//    @Mock
//    private TeamRepository teamRepository;
//
//    @Mock
//    private StadiumRepository stadiumRepository;
//
//    @InjectMocks
//    private UpdateMatchUseCaseImpl updateMatchUseCase;
//
//    @Test
//    public void testUpdateMatchUseCase() {
//        Stadium homeStadium = Stadium.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        Stadium awayStadium = Stadium.builder()
//                .id(2L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        Team homeTeam=Team.builder()
//                .name("Barcelona")
//                .abbreviation("BAR")
//                .stadium(homeStadium)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        Team awayTeam=Team.builder()
//                .name("PSV")
//                .abbreviation("PSV")
//                .stadium(awayStadium)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        StadiumEntity homeStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        StadiumEntity awayStadiumEntity = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        TeamEntity homeTeamEntity=TeamEntity.builder()
//                .name("Barcelona")
//                .abbreviation("BAR")
//                .stadium(homeStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        TeamEntity awayTeamEntity=TeamEntity.builder()
//                .name("PSV")
//                .abbreviation("PSV")
//                .stadium(awayStadiumEntity)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        MatchEntity expectedMatchEntity = MatchEntity.builder()
//                .id(1L)
//                .awayTeam(awayTeamEntity)
//                .homeTeam(homeTeamEntity)
//                .date(LocalDate.of(2020, 1, 1))
//                .stadium(homeStadiumEntity)
//                .build();
//
//        Team updatedhomeTeam=Team.builder()
//                .name("Ajax")
//                .abbreviation("AJ")
//                .stadium(homeStadium)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        UpdateMatchRequest updateMatchRequest =UpdateMatchRequest.builder()
//                .id(1L)
//                .awayTeam(awayTeam)
//                .homeTeam(updatedhomeTeam)
//                .stadium(homeStadium)
//                .date(LocalDate.of(2020, 1, 1))
//                .build();
//
//        when(matchRepository.findById(any(Long.class))).thenReturn(Optional.ofNullable(expectedMatchEntity));
//
//        updateMatchUseCase.updateMatch(updateMatchRequest);
//
//        assertEquals(updateMatchRequest.getHomeTeam(), expectedMatchEntity.getHomeTeam());
//
//        verify(matchRepository).findById(eq(updateMatchRequest.getId()));
//    }
}