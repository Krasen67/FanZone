package fontys.sem3.fanZone.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.Year;

@AllArgsConstructor
@Builder
@Data
public class Team {
    private long id;
    private String name;
    private String abbreviation;
    private String stadium;
    private Year year;
    private String logoURL;
}
