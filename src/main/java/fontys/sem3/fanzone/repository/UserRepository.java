package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.domainclasses.User;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
