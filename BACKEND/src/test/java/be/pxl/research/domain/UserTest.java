package be.pxl.research.domain;

import be.pxl.research.domain.User;
import be.pxl.research.domain.UserRole;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    public void testUserConstructorAndGetters() {
        UUID id = UUID.randomUUID();
        String email = "test@example.com";
        String password = "password";
        String username = "testuser";
        UserRole role = UserRole.ADMIN;

        User user = new User(id, email, password, username, role);

        assertEquals(id, user.getId());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(username, user.getUsername());
        assertEquals(role, user.getRole());
    }

    @Test
    public void testUserSetters() {
        User user = new User();

        UUID id = UUID.randomUUID();
        String email = "new@example.com";
        String password = "newpassword";
        String username = "newuser";
        UserRole role = UserRole.ZAAL;

        user.setId(id);
        user.setEmail(email);
        user.setPassword(password);
        user.setUsername(username);
        user.setRole(role);

        assertEquals(id, user.getId());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(username, user.getUsername());
        assertEquals(role, user.getRole());
    }
}