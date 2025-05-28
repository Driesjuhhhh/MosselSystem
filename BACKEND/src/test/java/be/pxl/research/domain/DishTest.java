package be.pxl.research.domain;

import be.pxl.research.domain.Dish;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class DishTest {

    @Test
    public void testDishConstructorAndGetters() {
        UUID id = UUID.randomUUID();
        String name = "Pasta";
        double price = 12.99;
        boolean isForChildren = true;
        boolean isConsumptionBon = false;

        Dish dish = new Dish(id, name, price, isForChildren, isConsumptionBon, "");

        assertEquals(id, dish.getId());
        assertEquals(name, dish.getName());
        assertEquals(price, dish.getPrice());
        assertTrue(dish.isForChildren());
        assertFalse(dish.isConsumptionBon());
    }

    @Test
    public void testDishSetters() {
        Dish dish = new Dish();

        UUID id = UUID.randomUUID();
        String name = "Pizza";
        double price = 15.99;
        boolean isForChildren = false;
        boolean isConsumptionBon = false;

        dish.setId(id);
        dish.setName(name);
        dish.setPrice(price);
        dish.setForChildren(isForChildren);
        dish.setConsumptionBon(isConsumptionBon);

        assertEquals(id, dish.getId());
        assertEquals(name, dish.getName());
        assertEquals(price, dish.getPrice());
        assertFalse(dish.isForChildren());
        assertFalse(dish.isConsumptionBon());
    }

    @Test
    public void testDishDefaultConstructor() {
        // Act
        Dish dish = new Dish();

        // Assert
        assertNotNull(dish);
        assertNull(dish.getId());
        assertNull(dish.getName());
        assertEquals(0.0, dish.getPrice());
        assertFalse(dish.isForChildren());
        assertFalse(dish.isConsumptionBon());
        assertNull(dish.getRemarks());
    }

    @Test
    public void testDishSetRemarks() {
        // Arrange
        Dish dish = new Dish();
        String remarks = "Extra spicy";

        // Act
        dish.setRemarks(remarks);

        // Assert
        assertEquals(remarks, dish.getRemarks());
    }

    @Test
    public void testDishGetRemarks() {
        // Arrange
        String remarks = "No onions";
        Dish dish = new Dish();
        dish.setRemarks(remarks);

        // Act
        String result = dish.getRemarks();

        // Assert
        assertEquals(remarks, result);
    }
}