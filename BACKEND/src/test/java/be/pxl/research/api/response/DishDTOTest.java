package be.pxl.research.api.response;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class DishDTOTest {

    @Test
    public void testNoArgsConstructor() {
        // Act
        DishDTO dishDTO = new DishDTO();

        // Assert
        assertNull(dishDTO.getId());
        assertNull(dishDTO.getName());
        assertEquals(0.0, dishDTO.getPrice());
        assertFalse(dishDTO.isForChildren());
        assertFalse(dishDTO.isConsumptionBon());
        assertNull(dishDTO.getRemarks());
    }

    @Test
    public void testAllArgsConstructor() {
        // Arrange
        UUID id = UUID.randomUUID();
        String name = "Pasta";
        double price = 12.99;
        boolean isForChildren = true;
        boolean isConsumptionBon = false;
        String remarks = "Extra cheese";

        // Act
        DishDTO dishDTO = new DishDTO(id, name, price, isForChildren, isConsumptionBon, remarks);

        // Assert
        assertEquals(id, dishDTO.getId());
        assertEquals(name, dishDTO.getName());
        assertEquals(price, dishDTO.getPrice());
        assertTrue(dishDTO.isForChildren());
        assertFalse(dishDTO.isConsumptionBon());
        assertEquals(remarks, dishDTO.getRemarks());
    }

    @Test
    public void testSettersAndGetters() {
        // Arrange
        DishDTO dishDTO = new DishDTO();

        UUID id = UUID.randomUUID();
        String name = "Pizza";
        double price = 15.99;
        boolean isForChildren = false;
        boolean isConsumptionBon = true;
        String remarks = "No onions";

        // Act
        dishDTO.setId(id);
        dishDTO.setName(name);
        dishDTO.setPrice(price);
        dishDTO.setForChildren(isForChildren);
        dishDTO.setConsumptionBon(isConsumptionBon);
        dishDTO.setRemarks(remarks);

        // Assert
        assertEquals(id, dishDTO.getId());
        assertEquals(name, dishDTO.getName());
        assertEquals(price, dishDTO.getPrice());
        assertFalse(dishDTO.isForChildren());
        assertTrue(dishDTO.isConsumptionBon());
        assertEquals(remarks, dishDTO.getRemarks());
    }
}