package be.pxl.research.api.response;

import java.util.UUID;

public class DishDTO {
    private UUID id;
    private String name;
    private double price;
    private boolean isForChildren;
    private boolean isConsumptionBon;
    private String remarks;

    public DishDTO() {
    }

    public DishDTO(UUID id, String name, double price, boolean isForChildren, boolean isConsumptionBon, String remarks) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.isForChildren = isForChildren;
        this.isConsumptionBon = isConsumptionBon;
        this.remarks = remarks;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isForChildren() {
        return isForChildren;
    }

    public void setForChildren(boolean forChildren) {
        isForChildren = forChildren;
    }

    public boolean isConsumptionBon() {
        return isConsumptionBon;
    }

    public void setConsumptionBon(boolean consumptionBon) {
        isConsumptionBon = consumptionBon;
    }
    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
