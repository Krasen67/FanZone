package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
    List<TicketEntity> findByMatch_Id(Long matchId);
    TicketEntity findBySeatId(Long seatId);
}
