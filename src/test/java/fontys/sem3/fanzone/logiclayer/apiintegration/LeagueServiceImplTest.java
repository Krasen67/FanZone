package fontys.sem3.fanzone.logiclayer.apiintegration;

import fontys.sem3.fanzone.domain.apidatadtos.LeagueDTO;
import fontys.sem3.fanzone.domain.apidatadtos.LeagueResponseDTO;
import fontys.sem3.fanzone.repository.LeagueRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LeagueServiceImplTest {
    @Mock
    private RestTemplate restTemplate;

    @Mock
    private LeagueRepository leagueRepository;

    @InjectMocks
    private LeagueServiceImpl leagueServiceImpl;

    @Test
    public void testSyncLeagues() {
        // Arrange
        String apiUrl = "https://www.thesportsdb.com/api/v1/json/3/all_leagues.php";
        LeagueResponseDTO mockResponse = mock(LeagueResponseDTO.class);
        when(restTemplate.getForObject(apiUrl, LeagueResponseDTO.class)).thenReturn(mockResponse);

        // Mock filtered leagues data
        when(mockResponse.getLeagues()).thenReturn(List.of(
                new LeagueDTO("English Premier League"),
                new LeagueDTO("German Bundesliga")
        ));

        when(leagueRepository.existsByLeagueName("English Premier League")).thenReturn(false);
        when(leagueRepository.existsByLeagueName("German Bundesliga")).thenReturn(false);

        // Act
        leagueServiceImpl.syncLeagues();

        // Assert
        verify(leagueRepository, times(2)).existsByLeagueName(anyString());
        verify(leagueRepository, times(2)).save(any());
    }

}