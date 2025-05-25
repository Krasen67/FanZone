package fontys.sem3.fanzone.logiclayer.apiintegration;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fontys.sem3.fanzone.domain.apidatadtos.TeamDTO;
import fontys.sem3.fanzone.repository.LeagueRepository;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final LeagueRepository leagueRepository;
    private final ObjectMapper objectMapper;
    private final RestTemplate restTemplate;
    private final TeamRepository teamRepository;



    @Override
    public void syncTeams() {
        List<LeagueEntity> allLeagues = leagueRepository.findAll();

        for (LeagueEntity league : allLeagues) {
            try {
                String encodedLeague = URLEncoder.encode(league.getLeagueName(), StandardCharsets.UTF_8);
                String apiUrl = "https://www.thesportsdb.com/api/v1/json/3/search_all_teams.php?l=" + encodedLeague;


                // Call API and get JSON response
                String jsonResponse = restTemplate.getForObject(apiUrl, String.class);

                // Parse JSON and extract "teams" array
                JsonNode rootNode = objectMapper.readTree(jsonResponse);
                JsonNode teamsNode = rootNode.path("teams");

                List<TeamDTO> dataDTOS = objectMapper.readValue(
                        teamsNode.toString(),
                        new TypeReference<>() {}
                );

                List<TeamEntity> teamsFromLeague = convertDataToTeams(dataDTOS,league);

                for (TeamEntity team : teamsFromLeague) {
                    TeamEntity existingTeam = teamRepository.findByName(team.getName());

                    if (existingTeam != null) {
                        team.setId(existingTeam.getId());  // preserve ID for update

                        // Set stadium capacity to 100 on the team entity you will save
                        if (team.getStadium() != null) {
                            team.getStadium().setCapacity(100);
                        }

                        teamRepository.save(team);
                    } else {
                        // If new team, set stadium capacity to 100 too
                        if (team.getStadium() != null) {
                            team.getStadium().setCapacity(100);
                        }
                        teamRepository.save(team);
                    }
                }
            } catch (Exception e) {
            }
        }
    }


    private List<TeamEntity> convertDataToTeams(List<TeamDTO> dataDTOS, LeagueEntity league) {
        List<TeamEntity> teams = new ArrayList<>();

        for (TeamDTO dataDTO : dataDTOS) {
            StadiumEntity stadium = StadiumEntity.builder()
                    .id(dataDTO.getStadiumId())
                    .name(dataDTO.getStadiumName())
                    .location(dataDTO.getLocation())
                    .capacity(dataDTO.getCapacity())
                    .build();

            TeamEntity team= TeamEntity.builder()
                    .id(dataDTO.getTeamId())
                    .name(dataDTO.getName())
                    .abbreviation(dataDTO.getAbbreviation())
                    .stadium(stadium)
                    .yearFormed((Integer.parseInt(dataDTO.getYearFormed())))
                    .logoURL(dataDTO.getLogoURL())
                    .league(league)
                    .build();

            teams.add(team);
        }

        return teams;
    }
}
