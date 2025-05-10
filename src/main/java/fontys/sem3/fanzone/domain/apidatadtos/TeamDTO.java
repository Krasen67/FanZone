package fontys.sem3.fanzone.domain.apidatadtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TeamDTO {

    @JsonProperty("idTeam")
    private  Long teamId;

    @JsonProperty("strTeam")
    private String name;

    @JsonProperty("strTeamShort")
    private String abbreviation;

    @JsonProperty("intFormedYear")
    private String yearFormed;

    @JsonProperty("strBadge")
    private String logoURL;

    @JsonProperty("idVenue")
    private  Long stadiumId;

    @JsonProperty("strStadium")
    private String stadiumName;

    @JsonProperty("strLocation")
    private String location;

    @JsonProperty("intStadiumCapacity")
    private int capacity;
}
