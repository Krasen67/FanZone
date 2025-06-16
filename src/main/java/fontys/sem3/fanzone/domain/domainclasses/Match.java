package fontys.sem3.fanzone.domain.domainclasses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
public class Match {
    private long id;
    private Team awayTeam;
    private Team homeTeam;
    private LocalDateTime dateAndTime;
    private Stadium stadium;
}
