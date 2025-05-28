package be.pxl.research.api.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderItemDTOTest {

    @Test
    public void testConstructorAndGetters() {
        OrderItemDTO dto = new OrderItemDTO("Pizza", 12.99, 2, "SENT", "Extra cheese");

        assertEquals("Pizza", dto.getTitle());
        assertEquals(12.99, dto.getPrice());
        assertEquals(2, dto.getQuantity());
        assertEquals("SENT", dto.getStatus());
        assertEquals("Extra cheese", dto.getNotes());
    }

    @Test
    public void testSetters() {
        OrderItemDTO dto = new OrderItemDTO(null, 0.0, 0, null, null);

        dto.setTitle("Burger");
        dto.setPrice(8.99);
        dto.setQuantity(1);
        dto.setStatus("PREPARING");
        dto.setNotes("No onions");

        assertEquals("Burger", dto.getTitle());
        assertEquals(8.99, dto.getPrice());
        assertEquals(1, dto.getQuantity());
        assertEquals("PREPARING", dto.getStatus());
        assertEquals("No onions", dto.getNotes());
    }
}