package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KitchenOrderRequestTest {
    @Test
    void testKitchenOrderRequest() {
        UUID orderDishId = UUID.randomUUID();
        int prepared = 2;

        KitchenOrderRequest request = new KitchenOrderRequest();
        request.setFamilyOrderId(orderDishId);
        request.setPrepared(prepared);

        assertEquals(prepared, request.getPrepared());
        assertEquals(orderDishId, request.getFamilyOrderId());
    }
}
