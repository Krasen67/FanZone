package fontys.sem3.fanZone.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
public class Match {
    private long id;
    private String awayTeam; //should be class team
    private String homeTeam; //should be class team
    private LocalDate date;
    private String stadium; //should be class stadium
}
