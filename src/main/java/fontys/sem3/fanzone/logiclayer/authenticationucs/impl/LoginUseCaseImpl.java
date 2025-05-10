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
        System.out.println("Starting login for username: " + loginRequestDTO.getUsername());

        UserEntity user;

        if(userRepository.findByUsername(loginRequestDTO.getUsername()) == null) {
            throw new UserNotFoundException("User not found");
        }else{
            user = userRepository.findByUsername(loginRequestDTO.getUsername());
        }


        System.out.println("User found: " + user.getUsername() + ", isActive: " + user.isActive());

        if (!user.isActive()) {
            throw new UserNotActiveException("User is not active");
        }

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        System.out.println("Generating token for user ID: " + user.getId() + ", role: " + user.getRole());

        String token = jwtTokenService.generateToken(user.getId(), user.getRole().toString());

        return LoginResponseDTO.builder()
                .token(token)
                .role(user.getRole().toString())
                .build();
    }
}
