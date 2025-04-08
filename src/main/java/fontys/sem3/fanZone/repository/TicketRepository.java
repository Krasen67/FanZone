package fontys.sem3.fanZone.repository;

import fontys.sem3.fanZone.domain.Ticket;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
}
