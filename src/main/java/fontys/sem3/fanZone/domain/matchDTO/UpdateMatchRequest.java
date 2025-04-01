package fontys.sem3.fanZone.domain.matchDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateMatchRequest {
    private long id;
    @NotNull
    private String awayTeam;
    @NotNull
    private String homeTeam;
    @Future
    private LocalDate date;
    @NotNull
    private String stadium;
}
