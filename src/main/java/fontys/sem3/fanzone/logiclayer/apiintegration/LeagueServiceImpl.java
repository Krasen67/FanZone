package fontys.sem3.fanzone.logiclayer.apiintegration;

import fontys.sem3.fanzone.domain.apidatadtos.LeagueDTO;
import fontys.sem3.fanzone.domain.apidatadtos.LeagueResponseDTO;
import fontys.sem3.fanzone.repository.LeagueRepository;
import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class LeagueServiceImpl implements LeagueService {

    private final RestTemplate restTemplate;
    private final LeagueRepository leagueRepository;

    public void syncLeagues() {
        String apiUrl = "https://www.thesportsdb.com/api/v1/json/3/all_leagues.php";

        try {
            // Fetch data from the API
            LeagueResponseDTO response = restTemplate.getForObject(apiUrl, LeagueResponseDTO.class);
            List<LeagueDTO> leagues = response.getLeagues();

            if (leagues != null) {
                List<LeagueDTO> filteredLeagues = leagues.stream()
                        .filter(league -> league.getName() != null && (
                                league.getName().equals("English Premier League") ||
                                        league.getName().equals("German Bundesliga") ||
                                        league.getName().equals("Italian Serie A") ||
                                        league.getName().equals("French Ligue 1") ||
                                        league.getName().equals("Spanish La Liga")
                        ))
                        .collect(Collectors.toList());

                for (LeagueDTO league : filteredLeagues) {
                   if(!leagueRepository.existsByLeagueName(league.getName())){
                        LeagueEntity leagueEntity = LeagueEntity.builder()
                                .leagueName(league.getName())
                                .build();

                        leagueRepository.save(leagueEntity);
                    }
                }
            }
        } catch (HttpClientErrorException e) {
            // Handle any errors, e.g., 404 or 500
            System.err.println("Error fetching leagues: " + e.getMessage());
        }
    }
}
