package fontys.sem3.fanzone.repository;


import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUsername(String username);
    long countByRole(UserRole role);

}
