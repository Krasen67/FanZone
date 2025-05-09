package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class UserRepositoryIT {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void saveUser(){
        UserEntity user = UserEntity.builder()
                .username("test")
                .password("test123")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        UserEntity savedUser = userRepository.save(user);

        UserEntity foundUser = entityManager.find(UserEntity.class, savedUser.getId());

        assertNotNull(foundUser);
        Assertions.assertEquals(savedUser.getId(), user.getId());
        Assertions.assertEquals(foundUser.getUsername(), user.getUsername());
        Assertions.assertEquals(foundUser.getPassword(), user.getPassword());
        Assertions.assertEquals(foundUser.getRole(), user.getRole());
        Assertions.assertEquals(foundUser.isActive(), user.isActive());
    }

    @Test
    public void findUserByUsername(){
        UserEntity user = UserEntity.builder()
                .username("test")
                .password("test123")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        UserEntity user2 = UserEntity.builder()
                .username("test2")
                .password("test1234")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        entityManager.persist(user);
        entityManager.persist(user2);

        Optional<UserEntity> foundUser = userRepository.findByUsername(user.getUsername());

        Assertions.assertTrue(foundUser.isPresent());
        Assertions.assertEquals(user.getId(), foundUser.get().getId());
        Assertions.assertEquals(user.getUsername(), foundUser.get().getUsername());
        Assertions.assertEquals(user.getPassword(), foundUser.get().getPassword());
        Assertions.assertEquals(user.getRole(), foundUser.get().getRole());
        Assertions.assertEquals(user.isActive(), foundUser.get().isActive());
    }

    @Test
    public void getAllUsers(){
        UserEntity user = UserEntity.builder()
                .username("test")
                .password("test123")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        UserEntity user2 = UserEntity.builder()
                .username("test2")
                .password("test1234")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        entityManager.persist(user);
        entityManager.persist(user2);

        List<UserEntity> foundUsers = userRepository.findAll();

        Assertions.assertEquals(2, foundUsers.size());
        Assertions.assertEquals(user.getId(), foundUsers.get(0).getId());
        Assertions.assertEquals(user2.getId(), foundUsers.get(1).getId());
    }

    @Test
    public void getAllUsersWhenEmpty(){
        UserEntity user = UserEntity.builder()
                .username("test")
                .password("test123")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        UserEntity user2 = UserEntity.builder()
                .username("test2")
                .password("test1234")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();


        List<UserEntity> foundUsers = userRepository.findAll();

        Assertions.assertEquals(0, foundUsers.size());
        Assertions.assertTrue(foundUsers.isEmpty());
    }

    @Test
    public void deleteUser(){
        UserEntity user = UserEntity.builder()
                .username("test")
                .password("test123")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        entityManager.persist(user);

        userRepository.delete(user);

        UserEntity foundUser = entityManager.find(UserEntity.class, user.getId());

        Assertions.assertNull(foundUser);
    }
}
