package be.pxl.research.api.request;

import java.time.LocalDateTime;

public class ChangeDateRequest {
    private LocalDateTime newDate;

    public ChangeDateRequest() {}

    public ChangeDateRequest(LocalDateTime newDate) {
        this.newDate = newDate;
    }

    public LocalDateTime getNewDate() {
        return newDate;
    }

    public void setNewDate(LocalDateTime newDate) {
        this.newDate = newDate;
    }
}
