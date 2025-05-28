package be.pxl.research.service;

import be.pxl.research.api.request.CreateOrderRequest;
import be.pxl.research.api.request.DishOrderRequest;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.api.response.DishDTO;
import be.pxl.research.api.response.OrderDTO;
import be.pxl.research.domain.*;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private DishRepository dishRepository;

    @Mock
    private FamilyRepository familyRepository;

    @Mock
    private DateRepository dateRepository;

    @Mock
    private OrderDishesRepository orderDishesRepository;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testPlaceOrder_Success() {
        // Arrange
        CreateOrderRequest request = new CreateOrderRequest();
        request.setFamilyName("Smith");
        request.setArrivalDateTime("2025-04-21T12:00:00");

        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(UUID.randomUUID());
        dishOrderRequest.setQuantity(2);
        request.setDishes(List.of(dishOrderRequest));

        Dish dish = new Dish(dishOrderRequest.getDishId(), "Pizza", 12.99, true, false, "");
        when(dishRepository.findById(dishOrderRequest.getDishId())).thenReturn(Optional.of(dish));

        Family family = new Family();
        family.setId(UUID.randomUUID());
        family.setFamilyName("Smith");

        Order order = new Order();
        order.setId(UUID.randomUUID());
        order.setFamily(family);
        OrderDishes od = new OrderDishes(UUID.randomUUID(), order, dish, 2, "Extra cheese");
        od.setStatus("Wachtend");
        order.setDishes(List.of(od));
        // order.setTotalCost(25.98); // 2 * 12.99

        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(familyRepository.save(any(Family.class))).thenReturn(family);

        // Act
        OrderDTO result = orderService.placeOrder(request);

        // Assert
        assertNotNull(result);
        assertEquals(order.getId(), result.getId());
        assertEquals("Smith", result.getFamilyName());
        assertEquals(25.98, result.getTotalCost(), 0.01); // Allow for floating-point precision
        verify(dishRepository, times(1)).findById(dishOrderRequest.getDishId());
        verify(orderRepository, times(1)).save(any(Order.class));
        verify(familyRepository, times(1)).save(any(Family.class));
    }

    @Test
    public void testPlaceOrder_FamilyNameMissing() {
        // Arrange
        CreateOrderRequest request = new CreateOrderRequest();

        // Act & Assert
        assertThrows(DishException.class, () -> orderService.placeOrder(request));
    }

    @Test
    public void testPlaceOrder_DishNotFound() {
        // Arrange
        CreateOrderRequest request = new CreateOrderRequest();
        request.setFamilyName("Smith");
        request.setArrivalDateTime("2025-04-21T12:00:00");

        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(UUID.randomUUID());
        dishOrderRequest.setQuantity(2);
        request.setDishes(List.of(dishOrderRequest));

        when(dishRepository.findById(dishOrderRequest.getDishId())).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(DishException.class, () -> orderService.placeOrder(request));
        verify(dishRepository, times(1)).findById(dishOrderRequest.getDishId());
    }

    @Test
    public void testPlaceOrder_AllDishesZeroQuantity() {
        // Arrange
        CreateOrderRequest request = new CreateOrderRequest();
        request.setFamilyName("Smith");
        request.setArrivalDateTime("2025-04-21T12:00:00");

        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(UUID.randomUUID());
        dishOrderRequest.setQuantity(0);
        request.setDishes(List.of(dishOrderRequest));

        // Act & Assert
        assertThrows(DishException.class, () -> orderService.placeOrder(request));
    }

    @Test
    public void testPlaceOrder_ArrivalDateMissing() {
        // Arrange
        CreateOrderRequest request = new CreateOrderRequest();
        request.setFamilyName("Smith");

        // Act & Assert
        assertThrows(DishException.class, () -> orderService.placeOrder(request));
    }

    @Test
    public void testGetDishes() {
        // Arrange
        Dish dish = new Dish(UUID.randomUUID(), "Pizza", 12.99, true, false, "Delicious");
        when(dishRepository.findAll()).thenReturn(List.of(dish));

        // Act
        List<DishDTO> result = orderService.getDishes();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Pizza", result.get(0).getName());
        verify(dishRepository, times(1)).findAll();
    }

    @Test
    public void testGetDates() {
        // Arrange
        LocalDateTime time = LocalDateTime.now();
        Date date = new Date(UUID.randomUUID(), time);
        when(dateRepository.findAll()).thenReturn(List.of(date));

        // Act
        List<DateDTO> result = orderService.getDates();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(time, result.get(0).getDate());
        verify(dateRepository, times(1)).findAll();
    }

    @Test
    public void testEditRemarks_Success() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        UUID dishId = UUID.randomUUID();
        String newRemark = "No onions";

        Family family = new Family();
        Order order = new Order();
        OrderDishes orderDishes = new OrderDishes(dishId, order, new Dish(), 1, "Old remark");
        orderDishes.setStatus(Status.WAITING.getBeschrijving());
        order.setDishes(List.of(orderDishes));
        family.setOrder(order);

        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));
        when(orderDishesRepository.save(any(OrderDishes.class))).thenReturn(orderDishes);

        // Act
        String result = orderService.editRemarks(familyId, dishId, newRemark);

        // Assert
        assertEquals("Opmerking succesvol gewijzigd", result);
        assertEquals(newRemark, orderDishes.getRemark());
        verify(familyRepository, times(1)).findById(familyId);
        verify(orderDishesRepository, times(1)).save(orderDishes);
    }

    @Test
    public void testEditRemarks_FamilyNotFound() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        UUID dishId = UUID.randomUUID();

        when(familyRepository.findById(familyId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(DishException.class, () -> orderService.editRemarks(familyId, dishId, "No onions"));
        verify(familyRepository, times(1)).findById(familyId);
    }

    @Test
    public void testEditRemarks_DishNotFound() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        UUID dishId = UUID.randomUUID();

        Family family = new Family();
        Order order = new Order();
        family.setOrder(order);
        order.setDishes(List.of());

        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));

        // Act & Assert
        assertThrows(DishException.class, () -> orderService.editRemarks(familyId, dishId, "No onions"));
        verify(familyRepository, times(1)).findById(familyId);
    }
}
