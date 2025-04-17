package fontys.sem3.fanzone.domain.matchdto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateMatchResponse {
    private final long matchId;
}
