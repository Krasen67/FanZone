package fontys.sem3.fanzone.domain.userdto;

import fontys.sem3.fanzone.domain.domainclasses.User;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GetAllUsersResponse {
    private List<User> users;
}
