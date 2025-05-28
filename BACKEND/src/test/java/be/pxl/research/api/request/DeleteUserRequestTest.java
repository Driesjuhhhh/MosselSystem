package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeleteUserRequestTest {

    @Test
    void testDeleteUserRequest() {
        DeleteUserRequest request = new DeleteUserRequest();
        request.setEmail("test@example.com");

        assertEquals("test@example.com", request.getEmail());
    }
}