package be.pxl.research.repository;
import be.pxl.research.domain.Family;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;


@Repository
public interface FamilyRepository extends JpaRepository<Family, UUID> {
    Family findByFamilyName(String familyName);
    Family findByTableNumber(int tableNumber);
    Family findByArrivalDateTime(String arrivalDateTime);
    List<Family> findAll();
}
