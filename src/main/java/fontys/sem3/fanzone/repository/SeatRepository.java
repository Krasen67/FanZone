package fontys.sem3.fanzone.repository;



import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.repository.entities.SeatEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface SeatRepository extends JpaRepository<SeatEntity, Long> {
    List<SeatEntity> findByMatch_Id(Long matchId);
    List<SeatEntity> findByMatch_IdAndSeatSection(Long matchId, SeatSection section);

}
