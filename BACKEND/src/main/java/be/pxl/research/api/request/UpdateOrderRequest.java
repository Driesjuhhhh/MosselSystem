package be.pxl.research.api.request;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public class UpdateOrderRequest {
    @NotNull
    private List<DishOrderRequest> dishes;


    public List<DishOrderRequest> getDishes() {
        return dishes;
    }

    public void setDishes(List<DishOrderRequest> dishes) {
        this.dishes = dishes;
    }
}
