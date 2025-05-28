package be.pxl.research.domain;

import be.pxl.research.api.response.FamilyOrderDTO;
import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class KitchenOrderTest {

    @Test
    public void testNoArgsConstructor() {
        // Act
        KitchenOrder kitchenOrder = new KitchenOrder();

        FamilyOrder order1 = new FamilyOrder.Builder()
                .name("Pizza")
                .price(12.99)
                .isForChildren(true)
                .isConsumptionBon(false)
                .quantity(2)
                .done(1)
                .dishId(UUID.randomUUID())
                .remarks("Extra cheese")
                .status("SENT")
                .build();

        FamilyOrder order2 = new FamilyOrder.Builder()
                .name("Burger")
                .price(8.99)
                .isForChildren(false)
                .isConsumptionBon(false)
                .quantity(1)
                .done(1)
                .dishId(UUID.randomUUID())
                .remarks("No onions")
                .status("SENT")
                .build();
        List<FamilyOrder> orders = List.of(order1, order2);

        kitchenOrder.setSentOrders(orders);
        // Assert
        assertNull(kitchenOrder.getId());
        assertNull(kitchenOrder.getFamilyId());
        assertNull(kitchenOrder.getTimerStart());
        assertNull(kitchenOrder.getMusselTimerStart());
        assertEquals(0, kitchenOrder.getMusselAmount());
        assertNotNull(kitchenOrder.getFamilyOrders());
        assertEquals(orders, kitchenOrder.getSentOrders());
    }

    @Test
    public void testAllArgsConstructor() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        Timestamp timerStart = new Timestamp(System.currentTimeMillis());
        Timestamp musselTimerStart = new Timestamp(System.currentTimeMillis());
        int musselAmount = 5;

        FamilyOrder order1 = new FamilyOrder.Builder()
                .name("Pizza")
                .price(12.99)
                .isForChildren(true)
                .isConsumptionBon(false)
                .quantity(2)
                .done(1)
                .dishId(UUID.randomUUID())
                .remarks("Extra cheese")
                .status("SENT")
                .build();

        FamilyOrder order2 = new FamilyOrder.Builder()
                .name("Burger")
                .price(8.99)
                .isForChildren(false)
                .isConsumptionBon(false)
                .quantity(1)
                .done(1)
                .dishId(UUID.randomUUID())
                .remarks("No onions")
                .status("SENT")
                .build();
        List<FamilyOrder> orders = List.of(order1, order2);

        // Act
        KitchenOrder kitchenOrder = new KitchenOrder(familyId, timerStart, musselTimerStart, orders, musselAmount);

        // Assert
        assertEquals(familyId, kitchenOrder.getFamilyId());
        assertEquals(timerStart, kitchenOrder.getTimerStart());
        assertEquals(musselTimerStart, kitchenOrder.getMusselTimerStart());
        assertEquals(musselAmount, kitchenOrder.getMusselAmount());
        assertEquals(2, kitchenOrder.getFamilyOrders().size());
    }

    @Test
    public void testSettersAndGetters() {
        // Arrange
        KitchenOrder kitchenOrder = new KitchenOrder();

        UUID familyId = UUID.randomUUID();
        Timestamp timerStart = new Timestamp(System.currentTimeMillis());
        Timestamp musselTimerStart = new Timestamp(System.currentTimeMillis());
        int musselAmount = 10;

        FamilyOrder order = new FamilyOrder.Builder()
                .name("Pasta")
                .price(10.99)
                .isForChildren(false)
                .isConsumptionBon(false)
                .quantity(3)
                .done(1)
                .dishId(UUID.randomUUID())
                .remarks("Gluten-free")
                .status("SENT")
                .build();
        List<FamilyOrder> orders = List.of(order);

        // Act
        kitchenOrder.setFamilyId(familyId);
        kitchenOrder.setTimerStart(timerStart);
        kitchenOrder.setMusselTimerStart(musselTimerStart);
        kitchenOrder.setMusselAmount(musselAmount);
        kitchenOrder.setFamilyOrders(orders);

        // Assert
        assertEquals(familyId, kitchenOrder.getFamilyId());
        assertEquals(timerStart, kitchenOrder.getTimerStart());
        assertEquals(musselTimerStart, kitchenOrder.getMusselTimerStart());
        assertEquals(musselAmount, kitchenOrder.getMusselAmount());
        assertEquals(1, kitchenOrder.getFamilyOrders().size());
    }
}
