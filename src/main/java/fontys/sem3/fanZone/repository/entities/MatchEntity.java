package fontys.sem3.fanZone.repository.entities;

import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.Year;

@Data
@Builder
public class MatchEntity {
    private long id;
    private Team awayTeam; //should be class team
    private Team homeTeam; //should be class team
    private LocalDate date;
    private Stadium stadium;
}
