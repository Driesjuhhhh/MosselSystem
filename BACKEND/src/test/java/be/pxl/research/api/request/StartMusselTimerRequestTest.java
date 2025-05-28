package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class StartMusselTimerRequestTest {

    @Test
    void testNoArgsConstructor() {
        // Act
        StartMusselTimerRequest request = new StartMusselTimerRequest();

        // Assert
        assertNull(request.getKitchenOrderId());
        assertEquals(0, request.getMusselAmount());
    }

    @Test
    void testAllArgsConstructor() {
        // Arrange
        UUID kitchenOrderId = UUID.randomUUID();
        Timestamp musselTimerStart = Timestamp.valueOf("2025-05-01 12:00:00");
        int musselAmount = 5;

        // Act
        StartMusselTimerRequest request = new StartMusselTimerRequest(kitchenOrderId, musselAmount);

        // Assert
        assertEquals(kitchenOrderId, request.getKitchenOrderId());
        assertEquals(musselAmount, request.getMusselAmount());
    }

    @Test
    void testSettersAndGetters() {
        // Arrange
        StartMusselTimerRequest request = new StartMusselTimerRequest();
        UUID kitchenOrderId = UUID.randomUUID();
        Timestamp musselTimerStart = Timestamp.valueOf("2025-05-01 12:00:00");
        int musselAmount = 10;

        // Act
        request.setKitchenOrderId(kitchenOrderId);
        request.setMusselAmount(musselAmount);

        // Assert
        assertEquals(kitchenOrderId, request.getKitchenOrderId());
        assertEquals(musselAmount, request.getMusselAmount());
    }
}