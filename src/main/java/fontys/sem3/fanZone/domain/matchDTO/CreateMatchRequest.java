package fontys.sem3.fanZone.domain.matchDTO;

import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.Future;
import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
@AllArgsConstructor
@Data
@Builder
public class CreateMatchRequest {
    @NotNull
    private Team awayTeam;
    @NotNull
    private Team homeTeam;
    @Future
    private LocalDate date;
    @NotNull
    private Stadium stadium;
}
