package fontys.sem3.fanzone.domain.authenticationdto;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterRequest {
    private String username;
    private String password;
    private UserRole role;
}
