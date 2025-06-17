package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.CartItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<CartItemEntity,Long> {
    List<CartItemEntity> findByUser_Id(Long userId);
    void deleteByUser_IdAndTicket_Id(Long userId, Long ticketId);
    boolean existsByUser_IdAndTicket_Id(Long userId, Long ticketId);
}
