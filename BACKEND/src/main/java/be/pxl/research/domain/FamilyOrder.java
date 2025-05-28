package be.pxl.research.domain;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "family_orders")
public class FamilyOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String name;
    private double price;
    private boolean isForChildren;
    private boolean isConsumptionBon;
    private int quantity;
    private int done;
    private UUID dishId;
    private String remarks;
    private String status;
    @ManyToOne(fetch = FetchType.EAGER)                // NEW
    @JoinColumn(name = "kitchen_order_id")            // NEW
    private KitchenOrder kitchenOrder;                // NEW



    // Default constructor required by JPA. No initialization needed here.
    public FamilyOrder() {
        // This constructor is intentionally empty.
    }

    // Builder pattern
    public static class Builder {
        private String name;
        private double price;
        private boolean isForChildren;
        private boolean isConsumptionBon;
        private int quantity;
        private int done;
        private UUID dishId;
        private String remarks;
        private String status;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public Builder isForChildren(boolean isForChildren) {
            this.isForChildren = isForChildren;
            return this;
        }

        public Builder isConsumptionBon(boolean isConsumptionBon) {
            this.isConsumptionBon = isConsumptionBon;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder done(int done) {
            this.done = done;
            return this;
        }

        public Builder dishId(UUID dishId) {
            this.dishId = dishId;
            return this;
        }

        public Builder remarks(String remarks) {
            this.remarks = remarks;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public FamilyOrder build() {
            FamilyOrder fo = new FamilyOrder();
            fo.setName(this.name);
            fo.setPrice(this.price);
            fo.setForChildren(this.isForChildren);
            fo.setConsumptionBon(this.isConsumptionBon);
            fo.setQuantity(this.quantity);
            fo.setDone(this.done);
            fo.setDishId(this.dishId);
            fo.setRemarks(this.remarks);
            fo.setStatus(this.status);
            return fo;
        }
    }

    public int getDone() {
        return done;
    }

    public void setDone(int done) {
        this.done = done;
    }

    public UUID getDishId() {
        return dishId;
    }

    public void setDishId(UUID dishId) {
        this.dishId = dishId;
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

    public boolean isForChildren() {
        return isForChildren;
    }

    public void setForChildren(boolean forChildren) {
        isForChildren = forChildren;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isConsumptionBon() {
        return isConsumptionBon;
    }

    public void setConsumptionBon(boolean consumptionBon) {
        isConsumptionBon = consumptionBon;
    }

    public KitchenOrder getKitchenOrder() {
        return kitchenOrder;
    }

    public void setKitchenOrder(KitchenOrder kitchenOrder) {
        this.kitchenOrder = kitchenOrder;
    }
}
