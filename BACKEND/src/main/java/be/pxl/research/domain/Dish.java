package be.pxl.research.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "dishes")
public class Dish {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String name;
    private double price;
    private boolean isForChildren;
    private boolean isConsumptionBon;
    private String remarks;

    public Dish() {
    }

    public Dish(UUID id, String name, double price, boolean isForChildren, boolean isConsumptionBon, String remarks) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.isForChildren = isForChildren;
        this.isConsumptionBon = isConsumptionBon;
        this.remarks = remarks;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public void setForChildren(boolean forChildren) {
        isForChildren = forChildren;
    }

    public boolean isForChildren() {
        return isForChildren;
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
