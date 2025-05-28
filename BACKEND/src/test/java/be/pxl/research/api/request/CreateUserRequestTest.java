package be.pxl.research.api.request;

import org.junit.jupiter.api.Test;

import be.pxl.research.domain.UserRole;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CreateUserRequestTest {

    @Test
    void testCreateUserRequest() {
        CreateUserRequest request = new CreateUserRequest();
        request.setEmail("test@example.com");
        request.setPassword("password123");
        request.setUsername("testuser");
        request.setRole(UserRole.ADMIN);

        assertEquals("test@example.com", request.getEmail());
        assertEquals("password123", request.getPassword());
        assertEquals("testuser", request.getUsername());
        assertEquals(UserRole.ADMIN, request.getRole());
    }
}