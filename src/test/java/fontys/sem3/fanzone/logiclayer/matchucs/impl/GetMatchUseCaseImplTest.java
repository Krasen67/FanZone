//package fontys.sem3.fanzone.logiclayer.matchucs.impl;
//
//
//import fontys.sem3.fanzone.domain.matchdto.GetAllMatchesResponse;
//import fontys.sem3.fanzone.repository.MatchRepository;
//import fontys.sem3.fanzone.repository.entities.LeagueEntity;
//import fontys.sem3.fanzone.repository.entities.MatchEntity;
//import fontys.sem3.fanzone.repository.entities.StadiumEntity;
//import fontys.sem3.fanzone.repository.entities.TeamEntity;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.time.LocalDate;
//import java.util.List;
//
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class GetMatchUseCaseImplTest {
//
//    @Mock
//    private MatchRepository matchRepository;
//
////    @InjectMocks
////    private GetMatchUseCaseImpl getMatchUseCaseImpl;
//
//
//    @Test
//    void getAllMatches() {
//        LeagueEntity league=LeagueEntity.builder()
//                .id(1L)
//                .leagueName("League")
//                .build();
//
//        StadiumEntity stadium1 = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        StadiumEntity stadium2 = StadiumEntity.builder()
//                .id(1L)
//                .name("Stadium")
//                .location("London")
//                .capacity(1234)
//                .build();
//
//        TeamEntity team1=TeamEntity.builder()
//                .id(1L)
//                .league(league)
//                .name("Barcelona")
//                .abbreviation("BAR")
//                .stadium(stadium1)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        TeamEntity team2=TeamEntity.builder()
//                .id(2L)
//                .league(league)
//                .name("PSV")
//                .abbreviation("PSV")
//                .stadium(stadium2)
//                .yearFormed(1234)
//                .logoURL("http/asd")
//                .build();
//
//        MatchEntity match= MatchEntity.builder()
//                .awayTeam(team1)
//                .homeTeam(team2)
//                .stadium(stadium2)
//                .date(LocalDate.now())
//                .build();
//
//        when(matchRepository.findAll()).thenReturn(List.of(match));
//
////        GetAllMatchesResponse result=getMatchUseCaseImpl.getAllMatches();
//
//        Assertions.assertNotNull(result);
//        Assertions.assertEquals(team1.getId(), result.getAllMatches().get(0).getAwayTeam().getId());
//        Assertions.assertEquals(team2.getId(), result.getAllMatches().get(0).getHomeTeam().getId());
//        Assertions.assertEquals(stadium2.getName(), result.getAllMatches().get(0).getStadium().getName());
//        Assertions.assertEquals(match.getDate(), result.getAllMatches().get(0).getDate());
//        verify(matchRepository).findAll();
//    }
//
//    @Test
//    public void getAllMatchesWhenEmpty() {
//
//        when(matchRepository.findAll()).thenReturn(List.of());
//
//        GetAllMatchesResponse result=getMatchUseCaseImpl.getAllMatches();
//
//        Assertions.assertTrue(result.getAllMatches().isEmpty());
//        verify(matchRepository).findAll();
//    }
//}