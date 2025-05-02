package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.domain.authenticationdto.RegisterRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterResponseDTO;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RegisterUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RegisterUseCaseImpl implements RegisterUseCase {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;


    @Override
    public RegisterResponseDTO registerUser(RegisterRequestDTO requestDTO) {
        UserEntity user=convertUser(requestDTO);

        UserEntity savedUser=userRepository.save(user);

        return RegisterResponseDTO.builder()
                .id(savedUser.getId())
                .build();
    }

    private UserEntity convertUser(RegisterRequestDTO requestDTO) {
        return UserEntity.builder()
                .username(requestDTO.getUsername())
                .password(passwordEncoder.encode(requestDTO.getPassword()))
                .role(requestDTO.getRole())
                .isActive(true)
                .build();
    }
}
