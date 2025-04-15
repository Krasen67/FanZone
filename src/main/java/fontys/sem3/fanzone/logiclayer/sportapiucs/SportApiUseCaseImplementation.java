package fontys.sem3.fanzone.logiclayer.sportapiucs;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fontys.sem3.fanzone.domain.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class SportApiUseCaseImplementation implements SportApiUseCase {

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

            // Parse JSON and extract "teams" array
            JsonNode rootNode = objectMapper.readTree(jsonResponse);
            JsonNode teamsNode = rootNode.path("teams");

            if (teamsNode == null || teamsNode.isNull()) {
                return List.of();  // or Collections.emptyList();
            }



            List<JsonDataDTO> dataDTOS = objectMapper.readValue(
                    teamsNode.toString(),
                    new TypeReference<>() {
                    }
            );

            if (dataDTOS == null) {
                return List.of();
            }


            return  convertDataToTeams(dataDTOS);

        } catch (Exception e) {
            // Handle exceptions (you can log or rethrow as a runtime exception)
            throw new RuntimeException("Error fetching teams from the API", e);
        }
    }


    private List<Team> convertDataToTeams(List<JsonDataDTO> dataDTOS) {
        List<Team> teams = new ArrayList<>();

        for (JsonDataDTO dataDTO : dataDTOS) {
            Stadium stadium = Stadium.builder()
                    .id(dataDTO.getStadiumId())
                    .name(dataDTO.getStadiumName())
                    .location(dataDTO.getLocation())
                    .capacity(dataDTO.getCapacity())
                    .build();

            Team team= Team.builder()
                    .id(dataDTO.getTeamId())
                    .name(dataDTO.getName())
                    .abbreviation(dataDTO.getAbbreviation())
                    .stadium(stadium)
                    .yearFormed(Year.of(Integer.parseInt(dataDTO.getYearFormed())))
                    .logoURL(dataDTO.getLogoURL())
                    .build();

            teams.add(team);
        }

        return teams;
    }

    public JsonDataDTO fetchTeamByName(String teamName) {
        try {
            String encodedName = URLEncoder.encode(teamName.trim(), StandardCharsets.UTF_8);
            String apiUrl = "https://www.thesportsdb.com/api/v1/json/3/searchteams.php?t=" + encodedName;

            String jsonResponse = restTemplate.getForObject(apiUrl, String.class);
            JsonNode rootNode = objectMapper.readTree(jsonResponse);
            JsonNode teamNode = rootNode.path("teams");

            if (teamNode == null || !teamNode.isArray() || teamNode.size() == 0) {
                return null; // or throw exception depending on your use case
            }

            JsonDataDTO dto = objectMapper.readValue(teamNode.get(0).toString(), JsonDataDTO.class);
            return dto;

        } catch (Exception e) {
            throw new RuntimeException("Error fetching team by name from the API", e);
        }
    }
    public Stadium fetchStadiumById(int stadiumId) {
        try {
            // Dynamically build API URL with stadium ID
            String apiUrl = "https://www.thesportsdb.com/api/v1/json/3/lookupvenue.php?id=" + stadiumId;
            System.out.println("Requesting URL: " + apiUrl);

            // Call API and get JSON response
            String jsonResponse = restTemplate.getForObject(apiUrl, String.class);

            // Parse JSON response
            JsonNode rootNode = objectMapper.readTree(jsonResponse);
            JsonNode venueNode = rootNode.path("venues");

            // Check if venue data is available
            if (venueNode == null || venueNode.isNull() || venueNode.size() == 0) {
                return null;  // Return null if no venue found
            }

            // Deserialize directly into a list of StadiumDTO
            List<StadiumDTO> stadiumDTOs = objectMapper.readValue(
                    venueNode.toString(),
                    new TypeReference<List<StadiumDTO>>() {}
            );

            // If no data is found, return null
            if (stadiumDTOs.isEmpty()) {
                return null;
            }

            // Convert the StadiumDTO to Stadium and return it
            return convertDataToStadium(stadiumDTOs.get(0));

        } catch (Exception e) {
            // Handle any exceptions (e.g., API call failures, JSON parsing errors)
            throw new RuntimeException("Error fetching stadium by ID from the API", e);
        }
    }

    private Stadium convertDataToStadium(StadiumDTO venueDTO) {
        return Stadium.builder()
                .id(venueDTO.getStadiumId())
                .name(venueDTO.getStadiumName())
                .location(venueDTO.getLocation())
                .capacity(venueDTO.getCapacity())
                .build();
    }

}