package be.pxl.research.api.response;

import java.util.UUID;

public class ColorTimerDTO {
    private UUID id;
    private String colorCode;

    private int hours;
    private int minutes;

    public ColorTimerDTO(UUID id, String colorCode, int hours, int minutes) {
        this.id = id;
        this.colorCode = colorCode;
        this.hours = hours;
        this.minutes = minutes;
    }

    public ColorTimerDTO() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getColorCode() {
        return colorCode;
    }

    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }
}
