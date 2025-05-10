package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.domain.userdto.UpdateUserRequest;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateUserUseCaseImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UpdateUserUseCaseImpl updateUserUseCase;

    @Test
    public void updateUser() {
        UpdateUserRequest updateUserRequest=UpdateUserRequest.builder()
                .id(1L)
                .username("new_username")
                .password("new_password")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        UserEntity existingUserEntity =UserEntity.builder()
                .id(1L)
                .username("username")
                .password("password")
                .role(UserRole.ADMIN)
                .isActive(true)
                .build();

        when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(existingUserEntity ));

        updateUserUseCase.updateUser(updateUserRequest);

        assertEquals(existingUserEntity .getUsername(),updateUserRequest.getUsername());
        assertEquals(existingUserEntity .getPassword(),updateUserRequest.getPassword());
        assertEquals(existingUserEntity .getRole(),updateUserRequest.getRole());
        verify(userRepository).findById(eq(updateUserRequest.getId()));
        verify(userRepository).save(existingUserEntity);
    }
}