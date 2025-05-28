package be.pxl.research.api.response;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class OrderDetailsDTOTest {

    @Test
    public void testConstructorAndGetters() {
        UUID id = UUID.randomUUID();
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> orders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 12.99, true, false, 2, 1, dishId1, "Extra cheese", "SENT")
        );

        OrderDetailsDTO dto = new OrderDetailsDTO(id, "Smith", 5, "2025-04-18T12:00:00", orders);

        assertEquals(id, dto.getId());
        assertEquals("Smith", dto.getFamilyName());
        assertEquals(5, dto.getTableNumber());
        assertEquals("2025-04-18T12:00:00", dto.getArrivalDateTime());
        assertEquals(orders, dto.getOrders());
    }

    @Test
    public void testNoArgsConstructor() {
        // Act
        OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO();

        // Assert
        assertNull(orderDetailsDTO.getId());
        assertNull(orderDetailsDTO.getFamilyName());
        assertEquals(0, orderDetailsDTO.getTableNumber());
        assertNull(orderDetailsDTO.getArrivalDateTime());
        assertNull(orderDetailsDTO.getOrders());
    }

    @Test
    public void testAllArgsConstructor() {
        // Arrange
        UUID id = UUID.randomUUID();
        String familyName = "Smith";
        int tableNumber = 5;
        String arrivalDateTime = "2025-04-18T12:00:00";
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> orders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 12.99, true, false, 2, 1, dishId1, "Extra cheese", "SENT")
        );

        // Act
        OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO(id, familyName, tableNumber, arrivalDateTime, orders);

        // Assert
        assertEquals(id, orderDetailsDTO.getId());
        assertEquals(familyName, orderDetailsDTO.getFamilyName());
        assertEquals(tableNumber, orderDetailsDTO.getTableNumber());
        assertEquals(arrivalDateTime, orderDetailsDTO.getArrivalDateTime());
        assertEquals(orders, orderDetailsDTO.getOrders());
    }

    @Test
    public void testSettersAndGetters() {
        // Arrange
        OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO();

        UUID id = UUID.randomUUID();
        String familyName = "Johnson";
        int tableNumber = 3;
        String arrivalDateTime = "2025-04-19T14:30:00";
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> orders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Burger", 8.99, false, false, 1, 1, dishId1, "No onions", "PREPARING")
        );

        // Act
        orderDetailsDTO.setId(id);
        orderDetailsDTO.setFamilyName(familyName);
        orderDetailsDTO.setTableNumber(tableNumber);
        orderDetailsDTO.setArrivalDateTime(arrivalDateTime);
        orderDetailsDTO.setOrders(orders);

        // Assert
        assertEquals(id, orderDetailsDTO.getId());
        assertEquals(familyName, orderDetailsDTO.getFamilyName());
        assertEquals(tableNumber, orderDetailsDTO.getTableNumber());
        assertEquals(arrivalDateTime, orderDetailsDTO.getArrivalDateTime());
        assertEquals(orders, orderDetailsDTO.getOrders());
    }
}