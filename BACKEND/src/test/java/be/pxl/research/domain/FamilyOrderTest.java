package be.pxl.research.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class FamilyOrderTest {
    @Test
    public void testAllArgsConstructorAndGetters() {
        // Arrange
        String name = "Pizza";
        double price = 12.99;
        boolean isForChildren = false;
        boolean isConsumptionBon = true;
        int quantity = 3;
        int done = 1;
        UUID dishId = UUID.randomUUID();
        String remarks = "Extra kaas";
        String status = "Verstuurd";

        // Act
        FamilyOrder order = new FamilyOrder.Builder()
            .name(name)
            .price(price)
            .isForChildren(isForChildren)
            .isConsumptionBon(isConsumptionBon)
            .quantity(quantity)
            .done(done)
            .dishId(dishId)
            .remarks(remarks)
            .status(status)
            .build();

        // Assert
        assertEquals(name, order.getName());
        assertEquals(price, order.getPrice());
        assertFalse(order.isForChildren());
        assertTrue(order.isConsumptionBon());
        assertEquals(quantity, order.getQuantity());
        assertEquals(done, order.getDone());
        assertEquals(dishId, order.getDishId());
        assertEquals(remarks, order.getRemarks());
        assertEquals(status, order.getStatus());
    }

    @Test
    public void testSettersAndGetters() {
        // Arrange
        FamilyOrder order = new FamilyOrder();
        UUID id = UUID.randomUUID();
        String name = "Spaghetti";
        double price = 10.0;
        boolean isForChildren = true;
        boolean isConsumptionBon = false;
        int quantity = 2;
        int done = 1;
        UUID dishId = UUID.randomUUID();
        String remarks = "Geen ui";
        String status = "Klaar";
        KitchenOrder kitchenOrder = new KitchenOrder();

        // Act
        order.setId(id);
        order.setName(name);
        order.setPrice(price);
        order.setForChildren(isForChildren);
        order.setConsumptionBon(isConsumptionBon);
        order.setQuantity(quantity);
        order.setDone(done);
        order.setDishId(dishId);
        order.setRemarks(remarks);
        order.setStatus(status);
        order.setKitchenOrder(kitchenOrder);

        // Assert
        assertEquals(id, order.getId());
        assertEquals(name, order.getName());
        assertEquals(price, order.getPrice());
        assertTrue(order.isForChildren());
        assertFalse(order.isConsumptionBon());
        assertEquals(quantity, order.getQuantity());
        assertEquals(done, order.getDone());
        assertEquals(dishId, order.getDishId());
        assertEquals(remarks, order.getRemarks());
        assertEquals(status, order.getStatus());
        assertEquals(kitchenOrder, order.getKitchenOrder());
    }
}
