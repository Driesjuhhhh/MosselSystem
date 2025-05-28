package be.pxl.research.api.response;

import be.pxl.research.api.response.FamilyDTO;
import be.pxl.research.api.response.FamilyOrderDTO;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class FamilyDTOTest {

    @Test
    public void testFamilyDTOConstructorAndGetters() {
        // Arrange
        UUID id = UUID.randomUUID();
        String familyName = "Smith";
        String arrivalDateTime = "2025-03-14T10:00:00";
        int tableNumber = 5;
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> orders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 12.99, true, false, 2, 1, dishId1, "", ""),
            FamilyOrderDTO.create(UUID.randomUUID(), "Burger", 8.99, false, false, 1, 1, dishId1, "", "")
        );

        // Act
        FamilyDTO familyDTO = new FamilyDTO(id, familyName, arrivalDateTime, tableNumber, orders);

        // Assert
        assertEquals(id, familyDTO.getId());
        assertEquals(familyName, familyDTO.getFamilyName());
        assertEquals(arrivalDateTime, familyDTO.getArrivalDateTime());
        assertEquals(tableNumber, familyDTO.getTableNumber());
        assertEquals(orders, familyDTO.getOrders());
    }

    @Test
    public void testFamilyDTOSetters() {
        // Arrange
        FamilyDTO familyDTO = new FamilyDTO();

        UUID id = UUID.randomUUID();
        String familyName = "Johnson";
        String arrivalDateTime = "2025-03-15T12:00:00";
        int tableNumber = 10;
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> orders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pasta", 10.99, false, false, 3, 1, dishId1, "", "")
        );

        // Act
        familyDTO.setId(id);
        familyDTO.setFamilyName(familyName);
        familyDTO.setArrivalDateTime(arrivalDateTime);
        familyDTO.setTableNumber(tableNumber);
        familyDTO.setOrders(orders);

        // Assert
        assertEquals(id, familyDTO.getId());
        assertEquals(familyName, familyDTO.getFamilyName());
        assertEquals(arrivalDateTime, familyDTO.getArrivalDateTime());
        assertEquals(tableNumber, familyDTO.getTableNumber());
        assertEquals(orders, familyDTO.getOrders());
    }

    @Test
    public void testFamilyDTOEmptyConstructor() {
        // Act
        FamilyDTO familyDTO = new FamilyDTO();

        // Assert
        assertNull(familyDTO.getId());
        assertNull(familyDTO.getFamilyName());
        assertNull(familyDTO.getArrivalDateTime());
        assertEquals(0, familyDTO.getTableNumber());
        assertNull(familyDTO.getOrders());
    }
}