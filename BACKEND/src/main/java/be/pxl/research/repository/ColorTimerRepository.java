package be.pxl.research.repository;


import be.pxl.research.domain.ColorTimer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ColorTimerRepository extends JpaRepository<ColorTimer, UUID> {
}
