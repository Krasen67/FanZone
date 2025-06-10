package fontys.sem3.fanzone.domain.matchdto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetMatchByTeamNameRequest {
    @NotBlank(message = "Team name cannot be empty")
    private String teamName;
    @NotNull
    private int page = 0;
    @NotNull
    private int size = 5;
}
