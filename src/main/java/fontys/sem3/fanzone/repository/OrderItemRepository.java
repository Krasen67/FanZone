package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.OrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Long> {

}
