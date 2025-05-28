package be.pxl.research.repository;

import be.pxl.research.domain.OrderDishes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderDishesRepository extends JpaRepository<OrderDishes, UUID> {
    List<OrderDishes> findByOrderId(UUID orderId);
    Optional<OrderDishes> findByOrderIdAndDishId(UUID orderId, UUID dishId);
}
