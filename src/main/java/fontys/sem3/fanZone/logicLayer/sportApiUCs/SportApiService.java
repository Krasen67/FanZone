package fontys.sem3.fanZone.logicLayer.sportApiUCs;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.StadiumDTO;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.domain.TeamDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class SportApiService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;


    public List<Team> fetchTeams(String leagueName) {
        try {
            // Dynamically build API URL
            String encodedLeague = URLEncoder.encode(leagueName.trim(), StandardCharsets.UTF_8);
            String apiUrl = "https://www.thesportsdb.com/api/v1/json/3/search_all_teams.php?l=" + encodedLeague;
            System.out.println("Requesting URL: " + apiUrl);

            // Call API and get JSON response
            String jsonResponse = restTemplate.getForObject(apiUrl, String.class);

            System.out.println("API Response: " + jsonResponse);

            // Parse JSON and extract "teams" array
            JsonNode rootNode = objectMapper.readTree(jsonResponse);
            JsonNode teamsNode = rootNode.path("teams");

            if (teamsNode == null || teamsNode.isNull()) {
                return List.of();  // or Collections.emptyList();
            }


            // Convert JSON array to List<TeamDTO>
            List<TeamDTO> teamDTOs = objectMapper.readValue(
                    teamsNode.toString(),
                    new TypeReference<>() {
                    }
            );

            if (teamDTOs == null) {
                return List.of();
            }


            // Convert List<TeamDTO> to List<Team> (Domain Objects)
            return teamDTOs.stream()
                    .map(this::mapDtoToTeam)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            // Handle exceptions (you can log or rethrow as a runtime exception)
            throw new RuntimeException("Error fetching teams from the API", e);
        }
    }


    private Team mapDtoToTeam(TeamDTO dto) {
        // Check if stadium is null to avoid NullPointerException
        StadiumDTO stadiumDTO = null;
        if (dto.getStadium() != null) {
            stadiumDTO = StadiumDTO.builder()
                    .name(dto.getStadium().getName())
                    .location(dto.getStadium().getLocation())
                    .capacity(dto.getStadium().getCapacity())
                    .build();
        } else {
            // Handle the case where stadium is null (e.g., set default values)
            stadiumDTO = StadiumDTO.builder()
                    .name("Unknown") // Set default values
                    .location("Unknown")
                    .capacity(0)
                    .build();
        }

        // Log stadium details to confirm it's being populated
        System.out.println("Stadium details: " + stadiumDTO.getName() + ", " + stadiumDTO.getLocation() + ", " + stadiumDTO.getCapacity());

        Stadium stadium = Stadium.builder()
                .name(stadiumDTO.getName())
                .location(stadiumDTO.getLocation())
                .capacity(stadiumDTO.getCapacity())
                .build();

        return Team.builder()
                .id(dto.getId())
                .name(dto.getName())
                .abbreviation(dto.getAbbreviation())
                .stadium(stadium)
                .yearFormed(Year.of(Integer.parseInt(dto.getYearFormed())))
                .logoURL(dto.getLogoURL())
                .build();
    }

}