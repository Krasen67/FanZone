package fontys.sem3.fanzone.logiclayer.useruscs;

import fontys.sem3.fanzone.domain.domainclasses.User;
import fontys.sem3.fanzone.domain.userdto.GetAllUsersResponse;

import java.util.List;

public interface GetAllUsersUseCase {
    GetAllUsersResponse getAllUsers();
}
