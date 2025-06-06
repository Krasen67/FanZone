package fontys.sem3.fanzone.domain.authenticationdto;

import lombok.Data;

@Data
public class RefreshTokenRequest {
    private String refreshToken;
}
