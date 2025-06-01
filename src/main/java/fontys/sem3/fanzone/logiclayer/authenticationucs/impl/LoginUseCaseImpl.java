package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.domain.authenticationdto.LoginRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.LoginResponseDTO;
import fontys.sem3.fanzone.exceptions.authenticationex.InvalidCredentialsException;
import fontys.sem3.fanzone.exceptions.authenticationex.UserNotActiveException;
import fontys.sem3.fanzone.exceptions.authenticationex.UserNotFoundException;
import fontys.sem3.fanzone.logiclayer.authenticationucs.LoginUseCase;
import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class LoginUseCaseImpl implements LoginUseCase {

    private UserRepository userRepository;
    private JwtTokenService jwtTokenService;
    private PasswordEncoder passwordEncoder;


    @Override
    public LoginResponseDTO loginUser(LoginRequestDTO loginRequestDTO) {
        UserEntity user = userRepository.findByUsername(loginRequestDTO.getUsername());

        if(user == null) {
            throw new UserNotFoundException("User not found");
        }


        if (!user.isActive()) {
            throw new UserNotActiveException("User is not active");
        }

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        String accessToken = jwtTokenService.generateAccessToken(user.getId(), user.getRole().toString());
        String refreshToken = jwtTokenService.generateRefreshToken(user.getId(), user.getRole().toString());


        return LoginResponseDTO.builder()
                .userId(user.getId())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .role(user.getRole().toString())
                .build();
    }
}
