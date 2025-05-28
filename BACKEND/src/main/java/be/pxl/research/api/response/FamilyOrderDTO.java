package be.pxl.research.api.response;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;

import java.util.UUID;

@JsonDeserialize(builder = FamilyOrderDTO.Builder.class)
public class FamilyOrderDTO {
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

    public FamilyOrderDTO(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
        this.isForChildren = builder.isForChildren;
        this.isConsumptionBon = builder.isConsumptionBon;
        this.quantity = builder.quantity;
        this.done = builder.done;
        this.dishId = builder.dishId;
        this.remarks = builder.remarks;
        this.status = builder.status;
    }


    @JsonCreator
    public static FamilyOrderDTO create(
            @JsonProperty("id") UUID id,
            @JsonProperty("name") String name,
            @JsonProperty("price") double price,
            @JsonProperty("isForChildren") boolean isForChildren,
            @JsonProperty("isConsumptionBon") boolean isConsumptionBon,
            @JsonProperty("quantity") int quantity,
            @JsonProperty("done") int done,
            @JsonProperty("dishId") UUID dishId,
            @JsonProperty("remarks") String remarks,
            @JsonProperty("status") String status) {
        return new Builder()
                .id(id)
                .name(name)
                .price(price)
                .isForChildren(isForChildren)
                .isConsumptionBon(isConsumptionBon)
                .quantity(quantity)
                .done(done)
                .dishId(dishId)
                .remarks(remarks)
                .status(status)
                .build();
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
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

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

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

        public FamilyOrderDTO build() {
            return new FamilyOrderDTO(this);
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
}
