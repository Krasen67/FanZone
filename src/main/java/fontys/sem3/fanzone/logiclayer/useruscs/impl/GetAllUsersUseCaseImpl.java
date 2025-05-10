package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.domain.domainclasses.User;
import fontys.sem3.fanzone.domain.userdto.GetAllUsersResponse;
import fontys.sem3.fanzone.logiclayer.useruscs.GetAllUsersUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetAllUsersUseCaseImpl implements GetAllUsersUseCase {

    private UserRepository userRepository;

    @Override
    @Transactional
    public GetAllUsersResponse getAllUsers() {
        List<UserEntity> allUsers = userRepository.findAll();

        return GetAllUsersResponse.builder()
                .users(convertUsers(allUsers))
                .build();
    }

    private List<User> convertUsers(List<UserEntity> users) {
        List<User> userList = new ArrayList<>();

        for (UserEntity user : users) {
            User user1=User.builder()
                    .id(user.getId())
                    .username(user.getUsername())
                    .password(user.getPassword())
                    .role(user.getRole())
                    .isActive(user.isActive())
                    .build();

            userList.add(user1);
        }

        return userList;
    }
}
