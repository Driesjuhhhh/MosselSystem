package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CreateDishRequestsTest {

    @Test
    void testCreateDishRequests() {
        UUID id = UUID.randomUUID();
        String name = "Dish Name";
        double price = 12.5;
        boolean isForChildren = true;
        boolean isConsumptionBon = false;

        CreateDishRequests request = new CreateDishRequests(id, name, price, isForChildren, isConsumptionBon);

        assertEquals(id, request.getId());
        assertEquals(name, request.getName());
        assertEquals(price, request.getPrice());
        assertEquals(isForChildren, request.isForChildren());
        assertEquals(isConsumptionBon, request.isConsumptionBon());
    }

    @Test
    void testSetters() {
        CreateDishRequests request = new CreateDishRequests();

        UUID id = UUID.randomUUID();
        String name = "Updated Dish";
        double price = 15.0;
        boolean isForChildren = false;
        boolean isConsumptionBon = true;

        request.setName(name);
        request.setPrice(price);
        request.setForChildren(isForChildren);
        request.setConsumptionBon(isConsumptionBon);

        assertEquals(name, request.getName());
        assertEquals(price, request.getPrice());
        assertEquals(isForChildren, request.isForChildren());
        assertEquals(isConsumptionBon, request.isConsumptionBon());
    }

    @Test
    void testDefaultConstructor() {
        CreateDishRequests request = new CreateDishRequests();
        assertNull(request.getId());
        assertNull(request.getName());
        assertEquals(0.0, request.getPrice());
        assertFalse(request.isForChildren());
        assertFalse(request.isConsumptionBon());
    }
}
