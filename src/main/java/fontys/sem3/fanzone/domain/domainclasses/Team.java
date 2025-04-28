package fontys.sem3.fanzone.domain.domainclasses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Builder
@Data
public class Team {
    private long id;
    private String name;
    private String abbreviation;
    private Stadium stadium;
    private int yearFormed;
    private String logoURL;
}
