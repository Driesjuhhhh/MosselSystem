package be.pxl.research.api.response;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class FamilyOrderDTOTest {

    @Test
    public void testConstructorAndGetters() {
        // Arrange
        UUID id = UUID.randomUUID();
        String name = "Pizza";
        double price = 12.99;
        boolean isForChildren = true;
        boolean isConsumptionBon = false;
        int quantity = 2;
        UUID dishId1 = UUID.randomUUID();

        // Act
        FamilyOrderDTO familyOrderDTO = FamilyOrderDTO.create(id, name, price, isForChildren, isConsumptionBon, quantity, 1, dishId1, "test", "SEND");

        // Assert
        assertEquals(id, familyOrderDTO.getId());
        assertEquals(name, familyOrderDTO.getName());
        assertEquals(price, familyOrderDTO.getPrice());
        assertTrue(familyOrderDTO.isForChildren());
        assertEquals(quantity, familyOrderDTO.getQuantity());
        assertEquals("SEND", familyOrderDTO.getStatus());
        assertEquals("test", familyOrderDTO.getRemarks());
        assertEquals(dishId1, familyOrderDTO.getDishId());
        assertEquals(1, familyOrderDTO.getDone());
    }

    @Test
    public void testSetters() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        FamilyOrderDTO familyOrderDTO = FamilyOrderDTO.create(null, null, 0.0, false, false, 0, 1, dishId, "", "");
        UUID id = UUID.randomUUID();
        String name = "Burger";
        double price = 8.99;
        boolean isForChildren = false;
        boolean isConsumptionBon = false;
        int quantity = 3;

        // Act
        familyOrderDTO.setId(id);
        familyOrderDTO.setName(name);
        familyOrderDTO.setPrice(price);
        familyOrderDTO.setForChildren(isForChildren);
        familyOrderDTO.setConsumptionBon(isConsumptionBon);
        familyOrderDTO.setQuantity(quantity);
        familyOrderDTO.setRemarks("test");
        familyOrderDTO.setStatus("SEND");
        familyOrderDTO.setDone(1);
        familyOrderDTO.setDishId(dishId);

        // Assert
        assertEquals(id, familyOrderDTO.getId());
        assertEquals(name, familyOrderDTO.getName());
        assertEquals(price, familyOrderDTO.getPrice());
        assertEquals(isForChildren, familyOrderDTO.isForChildren());
        assertEquals(isConsumptionBon, familyOrderDTO.isConsumptionBon());
        assertEquals(quantity, familyOrderDTO.getQuantity());
        assertEquals("test", familyOrderDTO.getRemarks());
        assertEquals("SEND", familyOrderDTO.getStatus());
        assertEquals(1, familyOrderDTO.getDone());
        assertEquals(dishId, familyOrderDTO.getDishId());
    }
}
