package fontys.sem3.fanzone.domain.domainclasses;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class User {
    private Long id;
    private String username;
    private String password;
    private UserRole role;
    private boolean isActive;
}
