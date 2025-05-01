package fontys.sem3.fanzone.domain.userdto;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateUserRequest {
    private Long id;
    private String username;
    private String password;
    private UserRole role;
    private boolean isActive;
}

