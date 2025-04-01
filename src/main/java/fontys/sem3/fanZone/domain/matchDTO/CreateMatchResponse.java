package fontys.sem3.fanZone.domain.matchDTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateMatchResponse {
    private final long matchId;
}
