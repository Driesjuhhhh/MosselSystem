package be.pxl.research.domain;


import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ColorTimerTest {

    @Test
    public void testColorTimerConstructorAndGetters() {
        UUID id = UUID.randomUUID();

        ColorTimer color = new ColorTimer("#FFFF00", 0, 30);
        color.setId(id);
        assertEquals(id, color.getId());
        assertEquals("#FFFF00", color.getColorCode());
        assertEquals(0, color.getHours());
        assertEquals(30, color.getMinutes());
    }

    @Test
    public void testColorTimerSetters() {
        UUID id = UUID.randomUUID();
        ColorTimer color = new ColorTimer();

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
