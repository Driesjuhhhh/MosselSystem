package be.pxl.research.api.request;

import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.api.response.KitchenOrderDTO;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UpdateKitchenOrderRequestTest {
    @Test
    void testUpdateKitchenOrderRequest() {
        UUID FamilyOrderId = UUID.randomUUID();

        UpdateKitchenOrderRequest request = new UpdateKitchenOrderRequest();
        request.setFamilyOrderId(FamilyOrderId);
        request.setPrepared(1);

        assertEquals(FamilyOrderId, request.getFamilyOrderId());
        assertEquals(1, request.getPrepared());


    }
}
