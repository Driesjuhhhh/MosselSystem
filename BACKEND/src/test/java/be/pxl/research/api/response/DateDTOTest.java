package be.pxl.research.api.response;

import be.pxl.research.api.response.DateDTO;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class DateDTOTest {

    @Test
    public void testDateDTO() {
        UUID id = UUID.randomUUID();
        LocalDateTime date = LocalDateTime.now();

        DateDTO dateDTO = new DateDTO(id, date);

        assertEquals(id, dateDTO.getId());
        assertEquals(date, dateDTO.getDate());
    }
}