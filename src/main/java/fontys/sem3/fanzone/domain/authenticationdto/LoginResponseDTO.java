package fontys.sem3.fanzone.domain.authenticationdto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDTO {
    private String token;
    private String role;
}
