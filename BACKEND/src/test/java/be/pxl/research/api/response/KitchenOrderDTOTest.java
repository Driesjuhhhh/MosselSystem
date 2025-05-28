package be.pxl.research.api.response;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class KitchenOrderDTOTest {

    @Test
    public void testConstructorAndGetters() {
        UUID id = UUID.randomUUID();
        UUID familyId = UUID.randomUUID();
        Timestamp timerStart = new Timestamp(System.currentTimeMillis());
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> sentOrders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 12.99, true, false, 2, 1, dishId1, "Extra cheese", "SENT")
        );

        KitchenOrderDTO dto = new KitchenOrderDTO(id, familyId, timerStart, sentOrders);

        assertEquals(id, dto.getId());
        assertEquals(familyId, dto.getFamilyId());
        assertEquals(timerStart, dto.getTimerStart());
        assertEquals(sentOrders, dto.getSentOrders());
    }

    @Test
    public void testSetters() {
        KitchenOrderDTO dto = new KitchenOrderDTO(null, null, null, null);

        UUID id = UUID.randomUUID();
        UUID familyId = UUID.randomUUID();
        Timestamp timerStart = new Timestamp(System.currentTimeMillis());
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> sentOrders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Burger", 8.99, false, false, 1, 1, dishId1, "No onions", "SENT")
        );

        dto.setId(id);
        dto.setFamilyId(familyId);
        dto.setTimerStart(timerStart);
        dto.setSentOrders(sentOrders);

        assertEquals(id, dto.getId());
        assertEquals(familyId, dto.getFamilyId());
        assertEquals(timerStart, dto.getTimerStart());
        assertEquals(sentOrders, dto.getSentOrders());
    }
}