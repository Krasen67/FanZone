package fontys.sem3.fanzone.domain.matchdto;

import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateMatchRequest {
    private Long id;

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
