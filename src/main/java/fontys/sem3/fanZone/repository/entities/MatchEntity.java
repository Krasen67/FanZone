package fontys.sem3.fanZone.repository.entities;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.Year;

@Data
@Builder
public class MatchEntity {
    private long id;
    private String awayTeam; //should be class team
    private String homeTeam; //should be class team
    private LocalDate date;
    private String stadium;
}
