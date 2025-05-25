package fontys.sem3.fanzone.domain.domainclasses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
public class Match {
    private long id;
    private Team awayTeam;
    private Team homeTeam;
    private LocalDate date;
    private Stadium stadium;

    @Builder.Default
    private int capacityLimit = 100;
}
