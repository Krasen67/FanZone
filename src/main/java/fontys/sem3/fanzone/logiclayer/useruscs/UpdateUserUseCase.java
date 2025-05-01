package fontys.sem3.fanzone.logiclayer.useruscs;

import fontys.sem3.fanzone.domain.domainclasses.User;
import fontys.sem3.fanzone.domain.userdto.UpdateUserRequest;

public interface UpdateUserUseCase {
    void updateUser(UpdateUserRequest request);
}
