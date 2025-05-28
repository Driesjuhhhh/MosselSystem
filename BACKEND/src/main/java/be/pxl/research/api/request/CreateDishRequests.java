package be.pxl.research.api.request;

import java.util.UUID;

public class CreateDishRequests {
    private UUID id;
    private String name;
    private double price;
    private boolean isForChildren;
    private boolean isConsumptionBon;

    public CreateDishRequests() {
    }

    public CreateDishRequests(UUID id, String name, double price, boolean isForChildren, boolean isConsumptionBon) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.isForChildren = isForChildren;
        this.isConsumptionBon = isConsumptionBon;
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
}
