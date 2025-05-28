package be.pxl.research.util;

import be.pxl.research.util.JwtUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class JwtUtilTest {

    @Test
    public void testGenerateToken() {
        // Arrange
        UUID id = UUID.randomUUID();
        String email = "test@example.com";
        String username = "testuser";
        String role = "ADMIN";

        // Act
        String token = JwtUtil.generateToken(id, email, username, role);

        // Assert
        assertNotNull(token);
        DecodedJWT decodedJWT = JWT.decode(token);

        assertEquals(email, decodedJWT.getSubject());
        assertEquals(id.toString(), decodedJWT.getClaim("id").asString());
        assertEquals(username, decodedJWT.getClaim("username").asString());
        assertEquals(role, decodedJWT.getClaim("role").asString());
        assertNotNull(decodedJWT.getIssuedAt());
        assertNotNull(decodedJWT.getExpiresAt());
        assertTrue(decodedJWT.getExpiresAt().after(decodedJWT.getIssuedAt()));
    }
}