package be.pxl.research.api.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class FamilyWithTableNumberDTO {

    private UUID id;
    private String familyName;
    private String arrivalDateTime;
    private int tableNumber;
    private List<FamilyOrderDTO> orders;
    private LocalDateTime arrivedDateTime;

    public FamilyWithTableNumberDTO() {
    }

    public FamilyWithTableNumberDTO(UUID id, String familyName, String arrivalDateTime, int tableNumber, List<FamilyOrderDTO> orders, LocalDateTime arrivedDateTime) {
        this.id = id;
        this.familyName = familyName;
        this.arrivalDateTime = arrivalDateTime;
        this.tableNumber = tableNumber;
        this.orders = orders;
        this.arrivedDateTime = arrivedDateTime;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public String getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(String arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public List<FamilyOrderDTO> getOrders() {
        return orders;
    }

    public void setOrders(List<FamilyOrderDTO> orders) {
        this.orders = orders;
    }

    public LocalDateTime getArrivedDateTime() {
        return arrivedDateTime;
    }

    public void setArrivedDateTime(LocalDateTime arrivedDateTime) {
        this.arrivedDateTime = arrivedDateTime;
    }
}
