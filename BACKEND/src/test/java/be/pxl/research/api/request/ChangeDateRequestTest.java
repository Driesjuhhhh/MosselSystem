package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ChangeDateRequestTest {

    @Test
    void testChangeDateRequest() {
        LocalDateTime newDate = LocalDateTime.now().plusDays(1);

        ChangeDateRequest request = new ChangeDateRequest(newDate);

        assertEquals(newDate, request.getNewDate());

        LocalDateTime updatedDate = LocalDateTime.now().plusDays(2);
        request.setNewDate(updatedDate);

        assertEquals(updatedDate, request.getNewDate());
    }

    @Test
    void testSetters() {
        ChangeDateRequest request = new ChangeDateRequest();

        LocalDateTime newDate = LocalDateTime.now().plusDays(3);
        request.setNewDate(newDate);

        assertEquals(newDate, request.getNewDate());
    }

    @Test
    void testDefaultConstructor() {
        ChangeDateRequest request = new ChangeDateRequest();
        assertNull(request.getNewDate());
    }
}