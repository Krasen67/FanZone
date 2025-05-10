package fontys.sem3.fanzone.logiclayer.apiintegration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FootballDataSyncAdapterTest {

    @Mock
    private LeagueService leagueService;

    @Mock
    private TeamService teamService;

    @InjectMocks
    private FootballDataSyncAdapter footballDataSyncAdapter;

    @Test
    public void testSyncData() {
        // Call the method
        footballDataSyncAdapter.syncData();

        // Verify that syncLeagues and syncTeams are called once
        verify(leagueService, times(1)).syncLeagues();
        verify(teamService, times(1)).syncTeams();
    }

}