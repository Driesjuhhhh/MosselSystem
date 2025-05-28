package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DishOrderRequestTest {

    @Test
    void testDishOrderRequest() {
        UUID dishId = UUID.randomUUID();
        int quantity = 2;
        String remark = "Extra spicy";

        DishOrderRequest request = new DishOrderRequest();
        request.setDishId(dishId);
        request.setQuantity(quantity);
        request.setRemark(remark);

        assertEquals(dishId, request.getDishId());
        assertEquals(quantity, request.getQuantity());
        assertEquals(remark, request.getRemark());
    }
}