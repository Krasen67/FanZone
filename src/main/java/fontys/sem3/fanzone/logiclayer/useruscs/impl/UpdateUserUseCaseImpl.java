package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.domain.userdto.UpdateUserRequest;
import fontys.sem3.fanzone.logiclayer.useruscs.UpdateUserUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class UpdateUserUseCaseImpl implements UpdateUserUseCase {

    private final UserRepository userRepository;

    @Transactional
    @Override
    public void updateUser(UpdateUserRequest request) {
        UserEntity userEntity = userRepository.findById(request.getId()).orElse(null);

        if (userEntity != null) {
            userEntity.setUsername(request.getUsername());
            userEntity.setPassword(request.getPassword());
            userEntity.setRole(request.getRole());
            userEntity.setActive(request.isActive());
            userRepository.save(userEntity);
        }
    }
}
