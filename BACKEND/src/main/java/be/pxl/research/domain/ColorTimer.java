package be.pxl.research.domain;

import jakarta.persistence.*;

import java.util.UUID;
@Entity
@Table(name = "colorTimer")
public class ColorTimer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String colorCode;

    private int hours;
    private int minutes;

    public ColorTimer(String colorCode, int hours, int minutes) {
        this.colorCode = colorCode;
        this.hours = hours;
        this.minutes = minutes;
    }

    public ColorTimer() {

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
