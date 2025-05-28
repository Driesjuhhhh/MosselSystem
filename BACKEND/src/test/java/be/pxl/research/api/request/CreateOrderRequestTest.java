package be.pxl.research.api.request;

import be.pxl.research.api.request.CreateOrderRequest;
import be.pxl.research.api.request.DishOrderRequest;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CreateOrderRequestTest {

    @Test
    void testCreateOrderRequest() {
        String familyName = "Smith";
        String arrivalDateTime = "2025-04-02T12:00:00";
        DishOrderRequest dishOrder = new DishOrderRequest();
        List<DishOrderRequest> dishes = List.of(dishOrder);

        CreateOrderRequest request = new CreateOrderRequest();
        request.setFamilyName(familyName);
        request.setArrivalDateTime(arrivalDateTime);
        request.setDishes(dishes);

        assertEquals(familyName, request.getFamilyName());
        assertEquals(arrivalDateTime, request.getArrivalDateTime());
        assertEquals(dishes, request.getDishes());
    }
}