package fontys.sem3.fanZone.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.Year;

@Data
@AllArgsConstructor
@Builder
public class TeamDTO {
    private long id;
    @JsonProperty("strTeam")
    private String name;

    @JsonProperty("strTeamShort")
    private String abbreviation;

    private StadiumDTO stadium;

    @JsonProperty("intFormedYear")
    private String yearFormed;

    @JsonProperty("strBadge")
    private String logoURL;
}
