package be.pxl.research.domain;

import be.pxl.research.domain.Dish;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.OrderDishes;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class OrderDishesTest {

    @Test
    public void testOrderDishesConstructorAndGetters() {
        UUID id = UUID.randomUUID();
        Order order = new Order();
        Dish dish = new Dish();
        int quantity = 2;
        String remark = "Extra cheese";

        OrderDishes orderDishes = new OrderDishes(id, order, dish, quantity, remark);

        assertEquals(id, orderDishes.getId());
        assertEquals(order, orderDishes.getOrder());
        assertEquals(dish, orderDishes.getDish());
        assertEquals(quantity, orderDishes.getQuantity());
        assertEquals(remark, orderDishes.getRemark());

    }

    @Test
    public void testOrderDishesSetters() {
        OrderDishes orderDishes = new OrderDishes();

        UUID id = UUID.randomUUID();
        Order order = new Order();
        Dish dish = new Dish();
        int quantity = 3;
        String remark = "No onions";

        orderDishes.setId(id);
        orderDishes.setOrder(order);
        orderDishes.setDish(dish);
        orderDishes.setQuantity(quantity);
        orderDishes.setRemark(remark);
        orderDishes.setStatus(Status.WAITING.getBeschrijving());

        assertEquals(id, orderDishes.getId());
        assertEquals(order, orderDishes.getOrder());
        assertEquals(dish, orderDishes.getDish());
        assertEquals(quantity, orderDishes.getQuantity());
        assertEquals(remark, orderDishes.getRemark());
        assertEquals(Status.WAITING.getBeschrijving(), orderDishes.getStatus());



    }

    @Test
    public void testSetDone_PartialCompletion_ChangesStatusToPreparing() {
        OrderDishes orderDishes = new OrderDishes();
        orderDishes.setQuantity(3);
        orderDishes.setDone(1);

        assertEquals(1, orderDishes.getDone());
        assertEquals(Status.PREPARING.getBeschrijving(), orderDishes.getStatus());
    }
    @Test
    public void testSetDone_FullCompletion_ChangesStatusToDone() {
        OrderDishes orderDishes = new OrderDishes();
        orderDishes.setQuantity(2);
        orderDishes.setDone(2);

        assertEquals(2, orderDishes.getDone());
        assertEquals(Status.DONE.getBeschrijving(), orderDishes.getStatus());
    }
    @Test
    public void testSetDone_TooMuch_DoesNotExceedQuantity() {
        OrderDishes orderDishes = new OrderDishes();
        orderDishes.setQuantity(2);
        orderDishes.setDone(3);

        assertEquals(0, orderDishes.getDone());
        assertEquals(Status.PREPARING.getBeschrijving(), orderDishes.getStatus());
    }
    @Test
    public void testSetDone_Negative_DoesNotGoBelowZero() {
        OrderDishes orderDishes = new OrderDishes();
        orderDishes.setQuantity(2);
        orderDishes.setDone(-1);

        assertEquals(0, orderDishes.getDone());
        assertEquals(Status.PREPARING.getBeschrijving(), orderDishes.getStatus());
    }

    @Test
    public void testGetStatus_WhenStatusFieldIsNull_ReturnsOnbekendeStatus() throws Exception {
        OrderDishes orderDishes = new OrderDishes();

        var field = OrderDishes.class.getDeclaredField("status");
        field.setAccessible(true);
        field.set(orderDishes, null);

        assertEquals("Onbekende status", orderDishes.getStatus());
    }



}