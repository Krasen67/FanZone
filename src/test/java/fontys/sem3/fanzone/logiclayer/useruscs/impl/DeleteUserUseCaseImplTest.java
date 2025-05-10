package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteUserUseCaseImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private DeleteUserUseCaseImpl deleteUserUseCase;

    @Test
    public void deleteUser() {

        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(userEntity));
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);

        deleteUserUseCase.deleteUser(userEntity.getId());

        verify(userRepository).save(userEntity);
        assertFalse(userEntity.isActive());
    }

}