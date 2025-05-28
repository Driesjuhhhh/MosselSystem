package be.pxl.research.api.response;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class FamilyWithTableNumberDTOTest {

    @Test
    public void testNoArgsConstructor() {
        FamilyWithTableNumberDTO dto = new FamilyWithTableNumberDTO();
        assertNull(dto.getId());
        assertNull(dto.getFamilyName());
        assertNull(dto.getArrivalDateTime());
        assertEquals(0, dto.getTableNumber());
        assertNull(dto.getOrders());
        assertNull(dto.getArrivedDateTime());
    }

    @Test
    public void testAllArgsConstructor() {
        // Arrange
        UUID id = UUID.randomUUID();
        String familyName = "Smith";
        String arrivalDateTime = "2025-03-14T10:00:00";
        int tableNumber = 1;
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> orders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 12.99, true, false, 2, 1, dishId1, "", "")
        );
        LocalDateTime arrivedDateTime = LocalDateTime.now();

        // Act
        FamilyWithTableNumberDTO dto = new FamilyWithTableNumberDTO(id, familyName, arrivalDateTime, tableNumber, orders, arrivedDateTime);

        // Assert
        assertEquals(id, dto.getId());
        assertEquals(familyName, dto.getFamilyName());
        assertEquals(arrivalDateTime, dto.getArrivalDateTime());
        assertEquals(tableNumber, dto.getTableNumber());
        assertEquals(orders, dto.getOrders());
        assertEquals(arrivedDateTime, dto.getArrivedDateTime());
    }

    @Test
    public void testSettersAndGetters() {
        // Arrange
        FamilyWithTableNumberDTO dto = new FamilyWithTableNumberDTO();

        UUID id = UUID.randomUUID();
        String familyName = "Johnson";
        String arrivalDateTime = "2025-03-15T12:00:00";
        int tableNumber = 2;
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> orders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Burger", 8.99, false, false, 1, 1, dishId1, "", "")
        );
        LocalDateTime arrivedDateTime = LocalDateTime.now();

        // Act
        dto.setId(id);
        dto.setFamilyName(familyName);
        dto.setArrivalDateTime(arrivalDateTime);
        dto.setTableNumber(tableNumber);
        dto.setOrders(orders);
        dto.setArrivedDateTime(arrivedDateTime);

        // Assert
        assertEquals(id, dto.getId());
        assertEquals(familyName, dto.getFamilyName());
        assertEquals(arrivalDateTime, dto.getArrivalDateTime());
        assertEquals(tableNumber, dto.getTableNumber());
        assertEquals(orders, dto.getOrders());
        assertEquals(arrivedDateTime, dto.getArrivedDateTime());
    }
}