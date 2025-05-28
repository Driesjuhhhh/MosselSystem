package be.pxl.research.domain;

import be.pxl.research.domain.Family;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.OrderDishes;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    public void testOrderConstructorAndGetters() {
        UUID id = UUID.randomUUID();

        Order order = new Order(id);

        assertEquals(id, order.getId());
    }

    @Test
    public void testOrderSetters() {
        Order order = new Order();

        UUID id = UUID.randomUUID();
        double amountPaid = 100.50;
        Family family = new Family();

        Dish dish = new Dish();
        dish.setId(UUID.randomUUID());
        dish.setName("Test Dish");
        dish.setPrice(25.25);

        OrderDishes orderDish = new OrderDishes();
        orderDish.setDish(dish);
        orderDish.setQuantity(2); // 2 x 25.25 = 50.50
        orderDish.setOrder(order);

        List<OrderDishes> dishes = List.of(orderDish);

        order.setId(id);
        order.setDishes(dishes);
        order.setTotalCost();
        order.setAmountPaid(amountPaid);
        order.setFamily(family);

        assertEquals(id, order.getId());
        assertEquals(50.50, order.getTotalCost());
        assertEquals(amountPaid, order.getAmountPaid());
        assertEquals(family, order.getFamily());
        assertEquals(dishes, order.getDishes());
    }
}