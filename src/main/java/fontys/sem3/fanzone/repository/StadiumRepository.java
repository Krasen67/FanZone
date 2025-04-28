package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface StadiumRepository extends JpaRepository<StadiumEntity, Long> {
}
