package be.pxl.research.domain;

import be.pxl.research.domain.UserRole;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserRoleTest {

    @Test
    public void testUserRoleValues() {
        // Verify all enum values
        assertEquals("admin", UserRole.ADMIN.getRole());
        assertEquals("keuken", UserRole.KEUKEN.getRole());
        assertEquals("kassa", UserRole.KASSA.getRole());
        assertEquals("zaal", UserRole.ZAAL.getRole());
        assertEquals("keukenverantw", UserRole.KEUKENVERANTW.getRole());
    }

    @Test
    public void testUserRoleEnumValues() {
        // Verify the enum values array
        UserRole[] roles = UserRole.values();
        assertEquals(5, roles.length);
        assertEquals(UserRole.ADMIN, roles[0]);
        assertEquals(UserRole.KEUKEN, roles[1]);
        assertEquals(UserRole.KASSA, roles[2]);
        assertEquals(UserRole.ZAAL, roles[3]);
        assertEquals(UserRole.KEUKENVERANTW, roles[4]);
    }

    @Test
    public void testUserRoleValueOf() {
        // Verify the valueOf method
        assertEquals(UserRole.ADMIN, UserRole.valueOf("ADMIN"));
        assertEquals(UserRole.KEUKEN, UserRole.valueOf("KEUKEN"));
        assertEquals(UserRole.KASSA, UserRole.valueOf("KASSA"));
        assertEquals(UserRole.ZAAL, UserRole.valueOf("ZAAL"));
        assertEquals(UserRole.KEUKENVERANTW, UserRole.valueOf("KEUKENVERANTW"));
    }
}