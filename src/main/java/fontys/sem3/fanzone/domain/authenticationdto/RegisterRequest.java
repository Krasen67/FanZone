package fontys.sem3.fanzone.domain.authenticationdto;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterRequest {
    @NotBlank(message = "Username cannot be empty")
    private String username;
    @NotBlank(message = "Password cannot be empty")
    private String password;
    @NotNull(message = "Role cannot be empty")
    private UserRole role;
}
