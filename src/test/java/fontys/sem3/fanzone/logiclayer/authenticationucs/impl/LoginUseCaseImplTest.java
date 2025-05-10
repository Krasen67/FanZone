package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.authenticationdto.LoginRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.LoginResponseDTO;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.exceptions.authenticationex.InvalidCredentialsException;
import fontys.sem3.fanzone.exceptions.authenticationex.UserNotActiveException;
import fontys.sem3.fanzone.exceptions.authenticationex.UserNotFoundException;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoginUseCaseImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenService jwtTokenService;

    @InjectMocks
    private LoginUseCaseImpl loginUseCase;


    @Test
    public void loginUser() {
        LoginRequestDTO user=LoginRequestDTO.builder()
                .username("username")
                .password("password")
                .build();

        UserEntity userFromRepo=UserEntity.builder()
                .id(1L)
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(userRepository.findByUsername(any(String.class))).thenReturn((userFromRepo));
        when(passwordEncoder.matches(any(CharSequence.class), any(String.class))).thenReturn(true);
        when(jwtTokenService.generateToken(any(Long.class),any(String.class))).thenReturn("token");

        LoginResponseDTO loginResponseDTO=loginUseCase.loginUser(user);

        assertNotNull(loginResponseDTO);
        verify(userRepository).findByUsername(eq(user.getUsername()));
        verify(passwordEncoder).matches(eq("password"), eq(userFromRepo.getPassword()));
    }

    @Test
    public void testLoginUser_UserNotFound() {
        // Create the login request DTO
        LoginRequestDTO userRequest = LoginRequestDTO.builder()
                .username("nonexistent_user")
                .password("password")
                .build();

        // Mock the repository to return null for the user lookup
        when(userRepository.findByUsername("nonexistent_user")).thenReturn(null);

        // Assert that the UserNotFoundException is thrown when the method is called
        assertThrows(UserNotFoundException.class, () -> {
            loginUseCase.loginUser(userRequest);
        });

        // Verify the repository call
        verify(userRepository).findByUsername(eq(userRequest.getUsername()));
    }

    @Test
    public void testLoginUser_UserNotActive() {
        LoginRequestDTO userRequest = LoginRequestDTO.builder()
                .username("nonexistent_user")
                .password("password")
                .build();

        UserEntity userFromRepo=UserEntity.builder()
                .id(1L)
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .isActive(false)
                .build();

        when(userRepository.findByUsername(any(String.class))).thenReturn(userFromRepo);

        assertThrows(UserNotActiveException.class, () -> {
            loginUseCase.loginUser(userRequest);
        });

        verify(userRepository).findByUsername(eq(userRequest.getUsername()));
    }

    @Test
    public void testLoginUser_InvalidCredentials() {
        LoginRequestDTO userRequest = LoginRequestDTO.builder()
                .username("username")
                .password("passwor")
                .build();

        UserEntity userFromRepo=UserEntity.builder()
                .id(1L)
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(userRepository.findByUsername(any(String.class))).thenReturn(userFromRepo);

        assertThrows(InvalidCredentialsException.class, () -> {
            loginUseCase.loginUser(userRequest);
        });

        verify(userRepository).findByUsername(eq(userRequest.getUsername()));
    }

}