package be.pxl.research.api.response;

import be.pxl.research.api.response.LoginUserDTO;
import be.pxl.research.domain.UserRole;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class LoginUserDTOTest {

    @Test
    public void testLoginUserDTO() {
        UUID id = UUID.randomUUID();
        String email = "test@example.com";
        String username = "testuser";
        UserRole role = UserRole.ADMIN;
        String token = "jwt-token";

        LoginUserDTO loginUserDTO = new LoginUserDTO(id, email, username, role, token);

        assertEquals(id, loginUserDTO.getId());
        assertEquals(email, loginUserDTO.getEmail());
        assertEquals(username, loginUserDTO.getUsername());
        assertEquals(role, loginUserDTO.getRole());
        assertEquals(token, loginUserDTO.getToken());

        UUID newId = UUID.randomUUID();
        loginUserDTO.setId(newId);
        loginUserDTO.setEmail("new@example.com");
        loginUserDTO.setUsername("newuser");
        loginUserDTO.setRole(UserRole.ADMIN);
        loginUserDTO.setToken("new-jwt-token");

        assertEquals(newId, loginUserDTO.getId());
        assertEquals("new@example.com", loginUserDTO.getEmail());
        assertEquals("newuser", loginUserDTO.getUsername());
        assertEquals(UserRole.ADMIN, loginUserDTO.getRole());
        assertEquals("new-jwt-token", loginUserDTO.getToken());
    }
}