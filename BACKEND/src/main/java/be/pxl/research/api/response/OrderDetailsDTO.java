package be.pxl.research.api.response;

import java.util.List;
import java.util.UUID;

public class OrderDetailsDTO {
    private UUID id;
    private String familyName;
    private int tableNumber;
    private String arrivalDateTime;
    private List<FamilyOrderDTO> orders;

    // No-args constructor
    public OrderDetailsDTO() {
    }

    // All-args constructor (optional)
    public OrderDetailsDTO(UUID id, String familyName, int tableNumber, String arrivalDateTime, List<FamilyOrderDTO> orders) {
        this.id = id;
        this.familyName = familyName;
        this.tableNumber = tableNumber;
        this.arrivalDateTime = arrivalDateTime;
        this.orders = orders;
    }

    // Getters and setters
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

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public String getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(String arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }

    public List<FamilyOrderDTO> getOrders() {
        return orders;
    }

    public void setOrders(List<FamilyOrderDTO> orders) {
        this.orders = orders;
    }
}
