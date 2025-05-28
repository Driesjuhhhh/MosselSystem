package be.pxl.research.domain;

import be.pxl.research.domain.Date;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class DateTest {

    @Test
    public void testDateConstructorAndGetters() {
        UUID id = UUID.randomUUID();
        LocalDateTime date = LocalDateTime.now();

        Date dateEntity = new Date(id, date);

        assertEquals(id, dateEntity.getId());
        assertEquals(date, dateEntity.getDate());
    }

    @Test
    public void testDateSetters() {
        Date dateEntity = new Date();

        UUID id = UUID.randomUUID();
        LocalDateTime date = LocalDateTime.now();

        dateEntity.setId(id);
        dateEntity.setDate(date);

        assertEquals(id, dateEntity.getId());
        assertEquals(date, dateEntity.getDate());
    }
}