package fontys.sem3.fanZone.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class StadiumDTO {
    @JsonProperty("idVenue")
    private  Long stadiumId;

    @JsonProperty("strVenue")
    private String stadiumName;

    @JsonProperty("strLocation")
    private String location;

    @JsonProperty("intCapacity")
    private int capacity;
}
