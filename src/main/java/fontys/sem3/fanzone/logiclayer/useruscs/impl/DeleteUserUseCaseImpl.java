package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.logiclayer.useruscs.DeleteUserUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class DeleteUserUseCaseImpl implements DeleteUserUseCase {

    private UserRepository userRepository;

    @Transactional
    @Override
    public void deleteUser(Long id) {
        UserEntity userEntity=userRepository.findById(id).orElse(null);

        if (userEntity != null) {
            userEntity.setActive(false);
            userRepository.save(userEntity);
        }
    }
}
