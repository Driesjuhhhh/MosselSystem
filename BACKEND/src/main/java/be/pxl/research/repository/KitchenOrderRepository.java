package be.pxl.research.repository;

import be.pxl.research.domain.KitchenOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface KitchenOrderRepository extends JpaRepository<KitchenOrder, UUID> {
    @Query("""
           select distinct k
           from KitchenOrder k
           left join fetch k.familyOrders fo
           """)
    List<KitchenOrder> findAllWithFamilyOrders();
}
