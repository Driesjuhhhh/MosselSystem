package be.pxl.research.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CreateOrderRequest {

    @NotBlank
    private String familyName;

    @NotBlank
    private String arrivalDateTime;

    @NotNull
    private List<DishOrderRequest> dishes;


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

    public List<DishOrderRequest> getDishes() {
        return dishes;
    }

    public void setDishes(List<DishOrderRequest> dishes) {
        this.dishes = dishes;
    }

}

