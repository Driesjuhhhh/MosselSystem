package be.pxl.research.api.response;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class KitchenDTOTest {

    @Test
    public void testConstructorAndGetters() {
        // Arrange
        UUID id = UUID.randomUUID();
        Timestamp timerStart = new Timestamp(System.currentTimeMillis());
        Timestamp musselTimerStart = new Timestamp(System.currentTimeMillis());
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> sentOrders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 12.99, true, false, 2, 1, dishId1, "Extra cheese", "SENT")
        );

        // Act
        KitchenDTO dto = new KitchenDTO.Builder()
            .id(id)
            .tableNumber(1)
            .familyName("Smith")
            .timerStart(timerStart)
            .formattedTime("12:00 PM")
            .sentOrders(sentOrders)
            .musselTimerStart(musselTimerStart)
            .musselAmount(5)
            .build();

        // Assert
        assertEquals(id, dto.getId());
        assertEquals("Smith", dto.getFamilyName());
        assertEquals(timerStart, dto.getTimerStart());
        assertEquals("12:00 PM", dto.getFormattedTime());
        assertEquals(1, dto.getTableNumber());
        assertEquals(sentOrders, dto.getSentOrders());
        assertEquals(musselTimerStart, dto.getMusselTimerStart());
        assertEquals(5, dto.getMusselAmount());
    }

    @Test
    public void testSetters() {
        // Arrange
        KitchenDTO dto = new KitchenDTO.Builder()
            .id(UUID.randomUUID())
            .tableNumber(1)
            .familyName("Johnson")
            .timerStart(new Timestamp(System.currentTimeMillis()))
            .formattedTime("1:00 PM")
            .sentOrders(List.of(
                FamilyOrderDTO.create(UUID.randomUUID(), "Burger", 8.99, false, false, 1, 1, UUID.randomUUID(), "No onions", "SENT")
            ))
            .musselTimerStart(new Timestamp(System.currentTimeMillis()))
            .musselAmount(10)
            .build();

        // Act & Assert
        assertEquals("Johnson", dto.getFamilyName());
        assertEquals(1, dto.getTableNumber());
        assertEquals("1:00 PM", dto.getFormattedTime());
        assertEquals(10, dto.getMusselAmount());
        assertNotNull(dto.getSentOrders());
        assertNotNull(dto.getTimerStart());
        assertNotNull(dto.getMusselTimerStart());
    }
}
