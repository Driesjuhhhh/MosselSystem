package be.pxl.research.repository;

import be.pxl.research.domain.FamilyOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FamilyOrderRepository extends JpaRepository<FamilyOrder, UUID> {
    // Custom query methods can be defined here if needed
}
