package fontys.sem3.fanzone.repository;


import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUsername(String username);
    long countByRole(UserRole role);

}
