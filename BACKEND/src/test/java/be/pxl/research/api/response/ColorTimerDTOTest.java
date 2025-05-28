package be.pxl.research.api.response;

import be.pxl.research.domain.ColorTimer;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ColorTimerDTOTest {
    @Test
    public void testColorTimerDTOConstructorAndGetters() {
        UUID id = UUID.randomUUID();

        ColorTimerDTO color = new ColorTimerDTO(id, "#FFFF00", 0, 30);
        assertEquals(id, color.getId());
        assertEquals("#FFFF00", color.getColorCode());
        assertEquals(0, color.getHours());
        assertEquals(30, color.getMinutes());
    }

    @Test
    public void testColorTimerDTOSetters() {
        UUID id = UUID.randomUUID();
        ColorTimerDTO color = new ColorTimerDTO();

        color.setId(id);
        color.setColorCode("FF0000");
        color.setHours(30);
        color.setMinutes(30);
        assertEquals(id, color.getId());
        assertEquals("FF0000", color.getColorCode());
        assertEquals(30, color.getHours());
        assertEquals(30, color.getMinutes());
    }
}
