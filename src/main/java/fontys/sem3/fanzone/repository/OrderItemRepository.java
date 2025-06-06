package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.OrderItemEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Long> {
    @Query("""
    SELECT t.match.id, COUNT(t.match.id)
    FROM OrderItemEntity oi
    JOIN oi.ticket t
    GROUP BY t.match.id
    ORDER BY COUNT(t.match.id) DESC
    """)
    List<Object[]> findTopMatchSales(Pageable pageable);

    @Query("""
    SELECT m.homeTeam.id, COUNT(oi.id)
    FROM OrderItemEntity oi
    JOIN oi.ticket t
    JOIN t.match m
    GROUP BY m.homeTeam.id
    ORDER BY COUNT(oi.id) DESC
    """)
    List<Object[]> findTopHomeTeamsByTicketSales(Pageable pageable);


}
