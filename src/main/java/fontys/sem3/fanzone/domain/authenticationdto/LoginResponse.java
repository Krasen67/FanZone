package fontys.sem3.fanzone.domain.authenticationdto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private Long userId;
    private String accessToken;
    private String refreshToken;
    private String role;
}
