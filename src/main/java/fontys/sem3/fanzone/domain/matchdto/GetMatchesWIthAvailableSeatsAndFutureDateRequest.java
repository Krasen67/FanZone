package fontys.sem3.fanzone.domain.matchdto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetMatchesWIthAvailableSeatsAndFutureDateRequest {
    private int page=0;
    private int size = 5;
}
