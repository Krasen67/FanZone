package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
}
