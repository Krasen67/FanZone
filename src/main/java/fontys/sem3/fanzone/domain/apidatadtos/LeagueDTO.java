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
public class LeagueDTO {
    @JsonProperty("strLeague")
    private String name;
}
