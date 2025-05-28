package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ChangeDishRequestTest {

    @Test
    void testChangeDishRequest() {
        UUID id = UUID.randomUUID();
        String name = "Dish Name";
        double price = 10.0;
        boolean isForChildren = true;
        boolean isConsumptionBon = false;

        ChangeDishRequest request = new ChangeDishRequest(id, name, price, isForChildren, isConsumptionBon);

        assertEquals(id, request.getId());
        assertEquals(name, request.getName());
        assertEquals(price, request.getPrice());
        assertEquals(isForChildren, request.isForChildren());
        assertEquals(isConsumptionBon, request.isConsumptionBon());
    }

    @Test
    void testSetters() {
        ChangeDishRequest request = new ChangeDishRequest();

        UUID id = UUID.randomUUID();
        String name = "Updated Dish";
        double price = 20.0;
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
        ChangeDishRequest request = new ChangeDishRequest();
        assertNull(request.getId());
        assertNull(request.getName());
        assertEquals(0.0, request.getPrice());
        assertFalse(request.isForChildren());
        assertFalse(request.isConsumptionBon());
    }
}