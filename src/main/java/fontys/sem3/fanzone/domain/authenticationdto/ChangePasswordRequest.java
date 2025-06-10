package fontys.sem3.fanzone.domain.authenticationdto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ChangePasswordRequest {
    @NotBlank(message = "Username cannot be empty")
    private String username;
    @NotBlank(message = "Current password cannot be empty")
    private String oldPassword;
    @NotBlank(message = "New password cannot be empty")
    private String newPassword;
    @NotBlank(message = "Confirm new password cannot be empty")
    private String confirmPassword;
}
