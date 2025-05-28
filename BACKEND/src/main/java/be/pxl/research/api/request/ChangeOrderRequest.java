package be.pxl.research.api.request;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public class ChangeOrderRequest {

    @NotNull
    private List<DishOrderRequest> dishes;

    private int tableNumber;


    public int getTableNumber() {
        return tableNumber;
    }

    public List<DishOrderRequest> getDishes() {
        return dishes;
    }

    public void setTableNumber (int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public void setDish(List<DishOrderRequest> dishes) {
        this.dishes = dishes;
    }
}
