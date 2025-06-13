package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.domain.authenticationdto.ChangePasswordRequest;
import fontys.sem3.fanzone.domain.authenticationdto.ChangePasswordResponse;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.exceptions.authenticationex.PasswordsNotMatching;
import fontys.sem3.fanzone.exceptions.authenticationex.UserNotFoundException;
import fontys.sem3.fanzone.exceptions.authenticationex.WrongPassword;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ChangePasswordUseCaseImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ChangePasswordUseCaseImpl changePasswordUseCase;

    @Test
    void changePassword() {
        // Setup request
        ChangePasswordRequest request = ChangePasswordRequest.builder()
                .username("username")
                .oldPassword("oldPassword")
                .newPassword("newPassword")
                .confirmPassword("newPassword")
                .build();

        // Mock existing user
        UserEntity existingUser = UserEntity.builder()
                .id(1L)
                .username("username")
                .password("encodedOldPassword")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        // Mock updated user
        UserEntity userWithUpdatedPassword = UserEntity.builder()
                .id(1L)
                .username("username")
                .password("encodedNewPassword")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        // Mock repository behavior
        when(userRepository.findByUsername("username")).thenReturn(existingUser);
        when(userRepository.save(any(UserEntity.class))).thenReturn(userWithUpdatedPassword);
        when(passwordEncoder.matches("oldPassword", "encodedOldPassword")).thenReturn(true);
        when(passwordEncoder.encode("newPassword")).thenReturn("encodedNewPassword");

        // Execute
        ChangePasswordResponse response = changePasswordUseCase.changePassword(request);

        // Verify
        assertNotNull(response);
        verify(userRepository).findByUsername("username");
        verify(passwordEncoder).matches("oldPassword", "encodedOldPassword");
        verify(passwordEncoder).encode("newPassword");
    }

    @Test
    void changePassword_UserNotFound() {
        ChangePasswordRequest request = ChangePasswordRequest.builder()
                .username("username")
                .oldPassword("oldPassword")
                .newPassword("newPassword")
                .confirmPassword("newPassword")
                .build();

        when(userRepository.findByUsername("username")).thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> {
            changePasswordUseCase.changePassword(request);
        });

        // Verify the repository call
        verify(userRepository).findByUsername(eq(request.getUsername()));
    }

    @Test
    void changePassword_WrongPassword() {
        ChangePasswordRequest request = ChangePasswordRequest.builder()
                .username("username")
                .oldPassword("oldPassword")
                .newPassword("newPassword")
                .confirmPassword("newPassword")
                .build();

        UserEntity existingUser = UserEntity.builder()
                .id(1L)
                .username("username")
                .password("encodedOldPassword")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(userRepository.findByUsername("username")).thenReturn(existingUser);
        when(passwordEncoder.matches("oldPassword", "encodedOldPassword")).thenReturn(false);

        assertThrows(WrongPassword.class, () -> {
            changePasswordUseCase.changePassword(request);
        });

        // Verify the repository call
        verify(userRepository).findByUsername(eq(request.getUsername()));
        verify(passwordEncoder).matches("oldPassword", "encodedOldPassword");
    }

    @Test
    void changePassword_PasswordsNotMatching() {
        ChangePasswordRequest request = ChangePasswordRequest.builder()
                .username("username")
                .oldPassword("oldPassword")
                .newPassword("newPassword")
                .confirmPassword("password")
                .build();

        UserEntity existingUser = UserEntity.builder()
                .id(1L)
                .username("username")
                .password("encodedOldPassword")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(userRepository.findByUsername("username")).thenReturn(existingUser);
        when(passwordEncoder.matches("oldPassword", "encodedOldPassword")).thenReturn(true);

        assertThrows(PasswordsNotMatching.class, () -> {
            changePasswordUseCase.changePassword(request);
        });

        // Verify the repository call
        verify(userRepository).findByUsername(eq(request.getUsername()));
        verify(passwordEncoder).matches("oldPassword", "encodedOldPassword");
    }

}