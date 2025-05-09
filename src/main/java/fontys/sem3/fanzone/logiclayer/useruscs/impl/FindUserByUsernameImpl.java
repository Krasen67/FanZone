package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.logiclayer.useruscs.FindUserByUsernameUseCase;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.springframework.stereotype.Service;

@Service
public class FindUserByUsernameImpl implements FindUserByUsernameUseCase {

    @Override
    public UserEntity findUserByUsername(String username) {
        return null;
    }
}
