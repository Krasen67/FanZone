package fontys.sem3.fanzone.logiclayer.useruscs;

import fontys.sem3.fanzone.repository.entities.UserEntity;

public interface FindUserByUsernameUseCase {
    UserEntity findUserByUsername(String username);
}
