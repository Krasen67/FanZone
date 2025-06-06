package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.domain.authenticationdto.RegisterRequest;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterResponse;
import fontys.sem3.fanzone.exceptions.authenticationex.UserWithThisUsernameAlreadyExists;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RegisterUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RegisterUseCaseImpl implements RegisterUseCase {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;


    @Override
    public RegisterResponse registerUser(RegisterRequest requestDTO) {

        if(!checkForUsernameRepetition(requestDTO.getUsername())) {
            UserEntity user=convertUser(requestDTO);

            UserEntity savedUser=userRepository.save(user);

            return RegisterResponse.builder()
                    .id(savedUser.getId())
                    .build();
        }else{
            throw new UserWithThisUsernameAlreadyExists("User with this username already exists!");
        }
    }

    private boolean checkForUsernameRepetition(String username) {
        List<UserEntity> users=userRepository.findAll();

        for (UserEntity user:users) {
            if(user.getUsername().equals(username)) {
                return true;
            }
        }

        return false;
    }

    private UserEntity convertUser(RegisterRequest requestDTO) {
        return UserEntity.builder()
                .username(requestDTO.getUsername())
                .password(passwordEncoder.encode(requestDTO.getPassword()))
                .role(requestDTO.getRole())
                .isActive(true)
                .build();
    }
}
