package be.pxl.research.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StatusTest {
    @Test
    public void testGetDescription() {
        assertEquals("Wachtend", Status.WAITING.getBeschrijving());
        assertEquals("Verstuurd naar keuken", Status.PREPARING.getBeschrijving());
        assertEquals("Klaar", Status.DONE.getBeschrijving());
    }

    @Test
    public void testFromDescription_ValidValues() {
        assertEquals(Status.WAITING, Status.fromBeschrijving("Wachtend"));
        assertEquals(Status.PREPARING, Status.fromBeschrijving("Verstuurd naar keuken"));
        assertEquals(Status.DONE, Status.fromBeschrijving("Klaar"));
    }

    @Test
    public void testFromDescription_ValidValuesIgnoreCase() {
        assertEquals(Status.WAITING, Status.fromBeschrijving("wachtend"));
        assertEquals(Status.PREPARING, Status.fromBeschrijving("verStUurd nAar keUken"));
        assertEquals(Status.DONE, Status.fromBeschrijving("kLAAR"));
    }

    @Test
    public void testFromDescription_InvalidValue_ThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Status.fromBeschrijving("Niet bestaand");
        });

        assertEquals("Ongeldige statusbeschrijving: Niet bestaand", exception.getMessage());
    }

    @Test
    public void testFromDescription_Null_ThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Status.fromBeschrijving(null);
        });

        assertEquals("Ongeldige statusbeschrijving: null", exception.getMessage());
    }
}
