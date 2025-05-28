package be.pxl.research.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;
import java.util.UUID;

public class JwtUtil {

    private static final String SECRET_KEY = "AON1-MosselSouper-DMKR";

    // Private constructor to prevent instantiation
    private JwtUtil() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static String generateToken(UUID id, String email, String username, String role) {
        return JWT.create()
                .withSubject(email)
                .withClaim("id", id.toString())
                .withClaim("username", username)
                .withClaim("role", role)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
                .sign(Algorithm.HMAC256(SECRET_KEY));
    }
}