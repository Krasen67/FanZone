package fontys.sem3.fanZone.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StadiumDTO {
    private  Long id;
    @JsonProperty("strStadium")  // Mapping JSON field to Java field
    private String name;

    @JsonProperty("strLocation") // Mapping JSON field to Java field
    private String location;

    @JsonProperty("intStadiumCapacity") // Mapping JSON field to Java field
    private int capacity;

}
