package fontys.sem3.fanzone.domain.authenticationdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ChangePasswordResponse {
    private Long userId;
}
