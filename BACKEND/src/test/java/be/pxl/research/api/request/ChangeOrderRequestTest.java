package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChangeOrderRequestTest {

    @Test
    void testChangeOrderRequest() {
        int tableNumber = 5;
        DishOrderRequest dishOrder = new DishOrderRequest();
        List<DishOrderRequest> dishes = List.of(dishOrder);

        ChangeOrderRequest request = new ChangeOrderRequest();
        request.setTableNumber(tableNumber);
        request.setDish(dishes);

        assertEquals(tableNumber, request.getTableNumber());
        assertEquals(dishes, request.getDishes());
    }
}
