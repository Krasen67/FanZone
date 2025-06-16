package fontys.sem3.fanzone.domain.matchdto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Data
@Builder
public class CreateMatchRequest {
    @NotNull(message = "Away team cannot be empty")
    private Long awayTeamId;

    @NotNull(message = "Home team cannot be empty")
    private Long homeTeamId;

    @NotNull(message = "Date and time cannot be empty")
    @Future(message = "Date must be in the future")
    private LocalDateTime dateAndTime;

    @NotNull(message = "Stadium cannot be empty")
    private Long stadiumId;
}
