package be.pxl.research.api.response;

import be.pxl.research.api.response.UserDTO;
import be.pxl.research.domain.UserRole;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class UserDTOTest {

    @Test
    public void testUserDTO() {
        UUID id = UUID.randomUUID();
        String email = "test@example.com";
        String username = "testuser";
        UserRole role = UserRole.ADMIN;

        UserDTO userDTO = new UserDTO(id, email, username, role);

        assertEquals(id, userDTO.getId());
        assertEquals(email, userDTO.getEmail());
        assertEquals(username, userDTO.getUsername());
        assertEquals(role, userDTO.getRole());

        UUID newId = UUID.randomUUID();
        userDTO.setId(newId);
        userDTO.setEmail("new@example.com");
        userDTO.setUsername("newuser");
        userDTO.setRole(UserRole.ADMIN);

        assertEquals(newId, userDTO.getId());
        assertEquals("new@example.com", userDTO.getEmail());
        assertEquals("newuser", userDTO.getUsername());
        assertEquals(UserRole.ADMIN, userDTO.getRole());
    }
}