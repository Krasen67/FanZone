package fontys.sem3.fanzone.logiclayer.leagueucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.League;
import fontys.sem3.fanzone.domain.leaguedto.GetAllLeaguesResponse;
import fontys.sem3.fanzone.logiclayer.leagueucs.GetLeagueUseCase;
import fontys.sem3.fanzone.repository.LeagueRepository;
import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetLeagueUseCaseImplTest {

    @Mock
    private LeagueRepository leagueRepository;

    @InjectMocks
    private GetLeagueUseCaseImpl getLeagueUseCase;

    @Test
    public void getAllLeagues(){
        LeagueEntity leagueEntity = LeagueEntity.builder()
                .leagueName("League 1")
                .build();

        LeagueEntity leagueEntity2 = LeagueEntity.builder()
                .leagueName("League 2")
                .build();

        when(leagueRepository.findAll()).thenReturn(List.of(leagueEntity, leagueEntity2));

       GetAllLeaguesResponse actualResult = getLeagueUseCase.getAllLeagues();

        League league = League.builder()
                .id(0L)
                .name("League 1")
                .build();

        League League2 = League.builder()
                .id(0L)
                .name("League 2")
                .build();

        GetAllLeaguesResponse expectedResult=GetAllLeaguesResponse.builder()
                .leagues(Arrays.asList(league, League2))
                .build();

        assertEquals(expectedResult, actualResult);
        verify(leagueRepository).findAll();



    }

}