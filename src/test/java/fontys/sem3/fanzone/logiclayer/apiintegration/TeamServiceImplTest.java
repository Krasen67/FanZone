package fontys.sem3.fanzone.logiclayer.apiintegration;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fontys.sem3.fanzone.domain.apidatadtos.TeamDTO;
import fontys.sem3.fanzone.repository.LeagueRepository;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@ExtendWith(MockitoExtension.class)
class TeamServiceImplTest {

    @Mock
    private LeagueRepository leagueRepository;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private TeamRepository teamRepository;

    @InjectMocks
    private TeamServiceImpl teamServiceImpl;

    @Test
    void testSyncTeams() throws Exception {
        // Arrange
        LeagueEntity mockLeague = LeagueEntity.builder()
                .id(1L)
                .leagueName("English Premier League")
                .build();

        when(leagueRepository.findAll()).thenReturn(List.of(mockLeague));

        String fakeJson = "{ \"teams\": [] }";
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(fakeJson);

        JsonNode mockRoot = mock(JsonNode.class);
        JsonNode mockTeamsNode = mock(JsonNode.class);
        when(objectMapper.readTree(fakeJson)).thenReturn(mockRoot);
        when(mockRoot.path("teams")).thenReturn(mockTeamsNode);

        TeamDTO mockTeamDTO = new TeamDTO();
        mockTeamDTO.setTeamId(12345L);
        mockTeamDTO.setName("Manchester United");
        mockTeamDTO.setAbbreviation("MANU");
        mockTeamDTO.setStadiumId(54321L);
        mockTeamDTO.setStadiumName("Old Trafford");
        mockTeamDTO.setLocation("Manchester");
        mockTeamDTO.setCapacity(75000);
        mockTeamDTO.setYearFormed("1878");
        mockTeamDTO.setLogoURL("http://logo.png");

        List<TeamDTO> teamDTOs = List.of(mockTeamDTO);

        when(objectMapper.readValue(eq(mockTeamsNode.toString()), any(TypeReference.class)))
                .thenReturn(teamDTOs);

        when(teamRepository.findByName("Manchester United")).thenReturn(null);

        // Act
        teamServiceImpl.syncTeams();

        // Assert
        verify(teamRepository, times(1)).save(any(TeamEntity.class));
    }
}