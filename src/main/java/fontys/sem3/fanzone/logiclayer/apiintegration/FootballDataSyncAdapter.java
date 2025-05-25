package fontys.sem3.fanzone.logiclayer.apiintegration;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class FootballDataSyncAdapter {

    private final LeagueService leagueService;
    private final TeamService teamService;

    @Scheduled(cron = "0 0 0 1 1,4,7,10 *")
//    @PostConstruct
    public void syncData(){
        leagueService.syncLeagues();
        teamService.syncTeams();
    }
}
