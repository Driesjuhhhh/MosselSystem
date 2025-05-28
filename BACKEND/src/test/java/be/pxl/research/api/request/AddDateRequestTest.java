package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AddDateRequestTest {

    @Test
    void testAddDateRequest() {
        LocalDateTime date = LocalDateTime.now();

        AddDateRequest request = new AddDateRequest(date);

        assertNotNull(request.getId()); // Ensure the ID is generated
        assertEquals(date, request.getDate());
    }
}