package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.domain.authenticationdto.ChangePasswordRequest;
import fontys.sem3.fanzone.domain.authenticationdto.ChangePasswordResponse;
import fontys.sem3.fanzone.exceptions.authenticationex.PasswordsNotMatching;
import fontys.sem3.fanzone.exceptions.authenticationex.UserNotActiveException;
import fontys.sem3.fanzone.exceptions.authenticationex.UserNotFoundException;
import fontys.sem3.fanzone.exceptions.authenticationex.WrongPassword;
import fontys.sem3.fanzone.logiclayer.authenticationucs.ChangePasswordUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ChangePasswordUseCaseImpl implements ChangePasswordUseCase {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;


    @Transactional
    @Override
    public ChangePasswordResponse changePassword(ChangePasswordRequest request) {
        UserEntity user = userRepository.findByUsername(request.getUsername());

        if(user == null) {
            throw new UserNotFoundException("User with this username does not exist");
        }


        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new WrongPassword("Current password is incorrect!");
        }
        if(!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new PasswordsNotMatching("New password and confirm password do not match!");
        }

        String newPasswordHash = passwordEncoder.encode(request.getNewPassword());
        user.setPassword(newPasswordHash);
        UserEntity userWithNewPassword=userRepository.save(user);

        return ChangePasswordResponse.builder()
                .userId(userWithNewPassword.getId())
                .build();
    }
}
