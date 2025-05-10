package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.domain.authenticationdto.RegisterRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterResponseDTO;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.exceptions.authenticationex.UserWithThisUsernameAlreadyExists;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterUseCaseImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private RegisterUseCaseImpl registerUseCase;

    @Test
    public void registerUser() {
        RegisterRequestDTO userDTO = RegisterRequestDTO.builder()
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .build();

        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");

        UserEntity savedEntity = new UserEntity();
        savedEntity.setId(1L);
        savedEntity.setUsername("username");
        savedEntity.setPassword("encodedPassword");
        savedEntity.setRole(UserRole.CUSTOMER);

        when(userRepository.save(any(UserEntity.class))).thenReturn(savedEntity);

        RegisterResponseDTO result = registerUseCase.registerUser(userDTO);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(savedEntity.getId(), result.getId());

        verify(passwordEncoder).encode("password");
        verify(userRepository).save(any(UserEntity.class));
    }
    @Test
    public void registerUser_shouldThrowException_whenUsernameAlreadyExists() {
        // Arrange
        RegisterRequestDTO userDTO = RegisterRequestDTO.builder()
                .username("existingUser")
                .password("password")
                .role(UserRole.CUSTOMER)
                .build();

        UserEntity existingUser = UserEntity.builder()
                .id(1L)
                .username("existingUser")
                .password("someEncodedPassword")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(userRepository.findAll()).thenReturn(List.of(existingUser));

        // Act & Assert
        Assertions.assertThrows(UserWithThisUsernameAlreadyExists.class, () -> {
            registerUseCase.registerUser(userDTO);
        });

        verify(userRepository.findAll());
        verify(userRepository, never()).save(any(UserEntity.class)); // Should not try to save
    }
}