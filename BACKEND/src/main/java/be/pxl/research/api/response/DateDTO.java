package be.pxl.research.api.response;

import java.time.LocalDateTime;
import java.util.UUID;

public class DateDTO {
    private UUID id;
    private LocalDateTime date;

    public DateDTO(UUID id, LocalDateTime date) {
        this.id = id;
        this.date = date;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }
}