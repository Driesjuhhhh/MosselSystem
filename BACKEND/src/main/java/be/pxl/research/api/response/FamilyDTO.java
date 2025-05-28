package be.pxl.research.api.response;

import java.util.List;
import java.util.UUID;

public class FamilyDTO {

    private UUID id;
    private String familyName;
    private String arrivalDateTime;
    private int tableNumber;
    private List<FamilyOrderDTO> orders;

    public FamilyDTO() {
    }

    public FamilyDTO(UUID id, String familyName, String arrivalDateTime, int tableNumber, List<FamilyOrderDTO> orders) {
        this.id = id;
        this.familyName = familyName;
        this.arrivalDateTime = arrivalDateTime;
        this.tableNumber = tableNumber;
        this.orders = orders;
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
}
