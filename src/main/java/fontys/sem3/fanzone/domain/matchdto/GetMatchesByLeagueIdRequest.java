package fontys.sem3.fanzone.domain.matchdto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class GetMatchesByLeagueIdRequest {
    @NotNull
    private Long leagueId;
    @NotNull
    private int page = 0;
    @NotNull
    private int size = 5;
}
