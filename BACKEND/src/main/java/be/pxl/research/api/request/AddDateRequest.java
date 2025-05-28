package be.pxl.research.api.request;

import java.time.LocalDateTime;
import java.util.UUID;

public class AddDateRequest {
    private UUID id;
    private LocalDateTime date;

    public AddDateRequest(LocalDateTime date) {
        this.id = UUID.randomUUID();
        this.date = date;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
