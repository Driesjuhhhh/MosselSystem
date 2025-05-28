package be.pxl.research.service;

import be.pxl.research.api.request.DishOrderRequest;
import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.domain.Dish;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.OrderDishes;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.DishRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderDishHelperTest {

    @Mock
    private DishRepository dishRepository;

    @InjectMocks
    private OrderDishHelper orderDishHelper;

    private Order order;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        order = new Order();
        order.setDishes(new ArrayList<>());
    }

    @Test
    public void testUpdateOrderDishes_AddNewDish() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dishId);
        dishOrderRequest.setQuantity(2);

        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        updateOrderRequest.setDishes(List.of(dishOrderRequest));

        Dish dish = new Dish(dishId, "Pizza", 12.99, true, false, "");
        when(dishRepository.findById(dishId)).thenReturn(Optional.of(dish));

        // Act
        orderDishHelper.updateOrderDishes(order, updateOrderRequest);

        // Assert
        assertEquals(1, order.getDishes().size());
        assertEquals(2, order.getDishes().get(0).getQuantity());
        verify(dishRepository, times(1)).findById(dishId);
    }

    @Test
    public void testUpdateOrderDishes_UpdateExistingDish() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        Dish dish = new Dish(dishId, "Pizza", 12.99, true, false, "");
        OrderDishes existingOrderDish = new OrderDishes();
        existingOrderDish.setDish(dish);
        existingOrderDish.setQuantity(1);
        order.getDishes().add(existingOrderDish);

        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dishId);
        dishOrderRequest.setQuantity(3);

        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        updateOrderRequest.setDishes(List.of(dishOrderRequest));

        // Act
        orderDishHelper.updateOrderDishes(order, updateOrderRequest);

        // Assert
        assertEquals(1, order.getDishes().size());
        assertEquals(3, order.getDishes().get(0).getQuantity());
    }

    @Test
    public void testUpdateOrderDishes_RemoveDish() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        Dish dish = new Dish(dishId, "Pizza", 12.99, true, false, "");
        OrderDishes existingOrderDish = new OrderDishes();
        existingOrderDish.setDish(dish);
        existingOrderDish.setQuantity(1);
        order.getDishes().add(existingOrderDish);

        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dishId);
        dishOrderRequest.setQuantity(0);

        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        updateOrderRequest.setDishes(List.of(dishOrderRequest));

        // Act
        orderDishHelper.updateOrderDishes(order, updateOrderRequest);

        // Assert
        assertTrue(order.getDishes().isEmpty());
    }

    @Test
    public void testUpdateOrderDishes_DishNotFound() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dishId);
        dishOrderRequest.setQuantity(2);

        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        updateOrderRequest.setDishes(List.of(dishOrderRequest));

        when(dishRepository.findById(dishId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(DishException.class, () -> orderDishHelper.updateOrderDishes(order, updateOrderRequest));
        verify(dishRepository, times(1)).findById(dishId);
    }
    @Test
    public void testUpdateOrderDishes_NullStatusDish_UpdatesQuantity() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        Dish dish = new Dish(dishId, "Pasta", 9.99, false, false, "");
        OrderDishes existingOrderDish = new OrderDishes();
        existingOrderDish.setDish(dish);
        existingOrderDish.setQuantity(1);
        existingOrderDish.setStatus("wachtend");
        order.getDishes().add(existingOrderDish);

        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dishId);
        dishOrderRequest.setQuantity(3);

        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        updateOrderRequest.setDishes(List.of(dishOrderRequest));

        // Act
        orderDishHelper.updateOrderDishes(order, updateOrderRequest);

        // Assert
        assertEquals(1, order.getDishes().size());
        assertEquals(3, order.getDishes().get(0).getQuantity());
    }
    @Test
    public void testUpdateOrderDishes_StatusNotWaiting_AddsNewDish() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        Dish dish = new Dish(dishId, "Burger", 11.99, false, false, "");

        OrderDishes existingOrderDish = new OrderDishes();
        existingOrderDish.setDish(dish);
        existingOrderDish.setQuantity(2);
        existingOrderDish.setStatus("Klaar");
        order.getDishes().add(existingOrderDish);

        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dishId);
        dishOrderRequest.setQuantity(3);

        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        updateOrderRequest.setDishes(List.of(dishOrderRequest));

        when(dishRepository.findById(dishId)).thenReturn(Optional.of(dish));

        // Act
        orderDishHelper.updateOrderDishes(order, updateOrderRequest);

        // Assert
        assertEquals(2, order.getDishes().size());
        assertEquals(3, order.getDishes().get(1).getQuantity());
    }
    @Test
    public void testUpdateOrderDishes_MixedOperations() {
        UUID dishId1 = UUID.randomUUID();
        UUID dishId2 = UUID.randomUUID();
        UUID dishId3 = UUID.randomUUID();

        Dish dish1 = new Dish(dishId1, "Pizza", 12.99, true, false, "");
        Dish dish2 = new Dish(dishId2, "Pasta", 9.99, false, false, "");
        Dish dish3 = new Dish(dishId3, "Burger", 11.99, false, false, "");

        OrderDishes dish1InOrder = new OrderDishes();
        dish1InOrder.setDish(dish1);
        dish1InOrder.setQuantity(1);
        dish1InOrder.setStatus("Wachtend");

        OrderDishes dish2InOrder = new OrderDishes();
        dish2InOrder.setDish(dish2);
        dish2InOrder.setQuantity(1);
        dish2InOrder.setStatus("Wachtend");

        order.setDishes(new ArrayList<>(List.of(dish1InOrder, dish2InOrder)));

        DishOrderRequest req1 = new DishOrderRequest(); // update
        req1.setDishId(dishId1);
        req1.setQuantity(5);
        DishOrderRequest req2 = new DishOrderRequest(); // remove
        req2.setDishId(dishId2);
        req2.setQuantity(0);
        DishOrderRequest req3 = new DishOrderRequest(); // add
        req3.setDishId(dishId3);
        req3.setQuantity(2);

        UpdateOrderRequest update = new UpdateOrderRequest();
        update.setDishes(List.of(req1, req2, req3));

        when(dishRepository.findById(dishId3)).thenReturn(Optional.of(dish3));

        // Act
        orderDishHelper.updateOrderDishes(order, update);

        // Assert
        assertEquals(2, order.getDishes().size());
        assertEquals(dishId1, order.getDishes().get(0).getDish().getId());
        assertEquals(5, order.getDishes().get(0).getQuantity());

        assertEquals(dishId3, order.getDishes().get(1).getDish().getId());
        assertEquals(2, order.getDishes().get(1).getQuantity());
    }


}
