package fontys.sem3.fanzone.domain.matchdto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
@AllArgsConstructor
@Data
@Builder
public class CreateMatchRequest {
    @NotNull(message = "Away team ID cannot be null")
    private Long awayTeamId;

    @NotNull(message = "Home team ID cannot be null")
    private Long homeTeamId;

    @Future(message = "Date must be in the future")
    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Stadium ID cannot be null")
    private Long stadiumId;
}
