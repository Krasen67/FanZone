package fontys.sem3.fanZone.domain.matchDTO;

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
    private String awayTeam;
    @NotNull
    private String homeTeam;
    @Future
    private LocalDate date;
    @NotNull
    private String stadium;
}
