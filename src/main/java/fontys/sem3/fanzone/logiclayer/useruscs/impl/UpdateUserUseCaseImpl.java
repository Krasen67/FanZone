package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.domain.userdto.UpdateUserRequest;
import fontys.sem3.fanzone.logiclayer.useruscs.UpdateUserUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@AllArgsConstructor
public class UpdateUserUseCaseImpl implements UpdateUserUseCase {

    private final UserRepository userRepository;

    @Transactional
    @Override
    public void updateUser(UpdateUserRequest request) {
        UserEntity userEntity = userRepository.findById(request.getId()).orElse(null);

        if (userEntity != null) {
            updateFields(request);
        }
    }

    private void updateFields(UpdateUserRequest request) {
        UserEntity userEntity=UserEntity.builder()
                .id(request.getId())
                .username(request.getUsername())
                .password(request.getPassword())
                .role(request.getRole())
                .isActive(request.isActive())
                .build();

        userRepository.save(userEntity);
    }
}
