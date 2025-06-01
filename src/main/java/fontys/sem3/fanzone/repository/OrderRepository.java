package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository  extends JpaRepository<OrderEntity, Long> {
}
