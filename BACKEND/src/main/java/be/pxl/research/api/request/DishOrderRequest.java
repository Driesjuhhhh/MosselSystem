package be.pxl.research.api.request;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class DishOrderRequest {
    @NotNull
    private UUID dishId;

    @NotNull
    private int quantity;

    private String remark;

    public UUID getDishId() {
        return dishId;
    }

    public void setDishId(UUID dishId) {
        this.dishId = dishId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}