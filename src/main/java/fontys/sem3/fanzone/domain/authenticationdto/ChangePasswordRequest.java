package fontys.sem3.fanzone.domain.authenticationdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ChangePasswordRequest {
    private String username;
    private String oldPassword;
    private String newPassword;
    private String confirmPassword;
}
