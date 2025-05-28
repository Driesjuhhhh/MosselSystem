package be.pxl.research.service;

import be.pxl.research.api.request.ChangeOrderRequest;
import be.pxl.research.api.request.DishOrderRequest;
import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.api.response.FamilyDTO;
import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.api.response.FamilyWithTableNumberDTO;
import be.pxl.research.domain.Dish;
import be.pxl.research.domain.Family;
import be.pxl.research.domain.Order;
import be.pxl.research.domain.OrderDishes;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.DishRepository;
import be.pxl.research.repository.FamilyRepository;
import be.pxl.research.repository.OrderDishesRepository;
import be.pxl.research.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FamilyServiceTest {

    @Mock
    private FamilyRepository familyRepository;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderDishesRepository orderDishesRepository;

    @Mock
    private DishRepository dishRepository;

    @Mock
    private OrderDishHelper orderDishHelper;

    @InjectMocks
    private FamilyService familyService;

    private UUID familyId;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        familyId = UUID.randomUUID();
    }

    @Test
    public void testGetAllFamilies() {
        // Arrange
        Family family1 = new Family(UUID.randomUUID(), "Smith", "2025-03-14T10:00:00");
        Family family2 = new Family(UUID.randomUUID(), "Johnson", "2025-03-15T12:00:00");

        Order order1 = new Order();
        order1.setId(UUID.randomUUID());
        Order order2 = new Order();
        order2.setId(UUID.randomUUID());

        OrderDishes orderDish1 = new OrderDishes();
        orderDish1.setDish(new Dish(UUID.randomUUID(), "Pizza", 12.99, true, false, ""));
        orderDish1.setQuantity(2);

        OrderDishes orderDish2 = new OrderDishes();
        orderDish2.setDish(new Dish(UUID.randomUUID(), "Burger", 8.99, false, false, ""));
        orderDish2.setQuantity(1);

        when(familyRepository.findAll()).thenReturn(Arrays.asList(family1, family2));
        when(orderRepository.findByFamilyId(family1.getId())).thenReturn(order1);
        when(orderRepository.findByFamilyId(family2.getId())).thenReturn(order2);
        when(orderDishesRepository.findByOrderId(order1.getId())).thenReturn(List.of(orderDish1));
        when(orderDishesRepository.findByOrderId(order2.getId())).thenReturn(List.of(orderDish2));

        // Act
        List<FamilyDTO> families = familyService.getAllFamilies();

        // Assert
        assertEquals(2, families.size());
        assertEquals("Smith", families.get(0).getFamilyName());
        assertEquals("Pizza", families.get(0).getOrders().get(0).getName());
        assertEquals(2, families.get(0).getOrders().get(0).getQuantity());

        assertEquals("Johnson", families.get(1).getFamilyName());
        assertEquals("Burger", families.get(1).getOrders().get(0).getName());
        assertEquals(1, families.get(1).getOrders().get(0).getQuantity());
    }

    @Test
    public void testGetAllFamiliesWithTable() {
        // Arrange
        Family family1 = new Family(UUID.randomUUID(), "Smith", "2025-03-14T10:00:00");
        family1.setTableNumber(1);

        Family family2 = new Family(UUID.randomUUID(), "Johnson", "2025-03-15T12:00:00");
        family2.setTableNumber(2);

        Family family3 = new Family(UUID.randomUUID(), "NoTable", "2025-03-16T14:00:00");
        family3.setTableNumber(0); // this one should be filtered out

        Order order1 = new Order();
        order1.setId(UUID.randomUUID());
        Order order2 = new Order();
        order2.setId(UUID.randomUUID());
        Order order3 = new Order();
        order3.setId(UUID.randomUUID());

        // Dish for family1 - for children
        OrderDishes orderDish1 = new OrderDishes();
        orderDish1.setId(UUID.randomUUID());
        orderDish1.setDish(new Dish(UUID.randomUUID(), "Pizza", 12.99, true, false, ""));
        orderDish1.setQuantity(2);

        // Dish for family2 - not for children
        OrderDishes orderDish2 = new OrderDishes();
        orderDish2.setId(UUID.randomUUID());
        orderDish2.setDish(new Dish(UUID.randomUUID(), "Burger", 8.99, false, false, ""));
        orderDish2.setQuantity(1);

        when(familyRepository.findAll()).thenReturn(Arrays.asList(family1, family2, family3));
        when(orderRepository.findByFamilyId(family1.getId())).thenReturn(order1);
        when(orderRepository.findByFamilyId(family2.getId())).thenReturn(order2);
        when(orderRepository.findByFamilyId(family3.getId())).thenReturn(order3); // just in case
        when(orderDishesRepository.findByOrderId(order1.getId())).thenReturn(List.of(orderDish1));
        when(orderDishesRepository.findByOrderId(order2.getId())).thenReturn(List.of(orderDish2));
        when(orderDishesRepository.findByOrderId(order3.getId())).thenReturn(List.of()); // edge case

        // Act
        List<FamilyWithTableNumberDTO> families = familyService.getFamiliesWithTalble(); // Fixed method name

        // Assert
        assertEquals(2, families.size()); // family3 should be filtered out

        // Family 1 assertions
        FamilyWithTableNumberDTO familyDTO1 = families.get(0);
        assertEquals("Smith", familyDTO1.getFamilyName());
        assertEquals(1, familyDTO1.getTableNumber());
        assertEquals("2025-03-14T10:00:00", familyDTO1.getArrivalDateTime());

        assertEquals(1, familyDTO1.getOrders().size());
        FamilyOrderDTO orderDTO1 = familyDTO1.getOrders().get(0);
        assertEquals("Pizza", orderDTO1.getName());
        assertEquals(12.99, orderDTO1.getPrice());
        assertTrue(orderDTO1.isForChildren());
        assertEquals(2, orderDTO1.getQuantity());

        // Family 2 assertions
        FamilyWithTableNumberDTO familyDTO2 = families.get(1);
        assertEquals("Johnson", familyDTO2.getFamilyName());
        assertEquals(2, familyDTO2.getTableNumber());
        assertEquals("2025-03-15T12:00:00", familyDTO2.getArrivalDateTime());

        assertEquals(1, familyDTO2.getOrders().size());
        FamilyOrderDTO orderDTO2 = familyDTO2.getOrders().get(0);
        assertEquals("Burger", orderDTO2.getName());
        assertEquals(8.99, orderDTO2.getPrice());
        assertFalse(orderDTO2.isForChildren());
        assertEquals(1, orderDTO2.getQuantity());
    }

    @Test
    public void testGetFamilyById_Success() {
        // Arrange
        Family family = new Family();
        family.setId(familyId);
        family.setFamilyName("Smith");
        family.setArrivalDateTime("2025-03-14T10:00:00");
        family.setTableNumber(5);

        Order order = new Order();
        order.setId(UUID.randomUUID());
        order.setFamily(family);

        Dish dish = new Dish(UUID.randomUUID(), "Pizza", 12.99, true, false, "Extra cheese");
        OrderDishes orderDish = new OrderDishes(null, order, dish, 2, "No onions");

        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));
        when(orderRepository.findByFamilyId(familyId)).thenReturn(order);
        when(orderDishesRepository.findByOrderId(order.getId())).thenReturn(List.of(orderDish));

        // Act
        FamilyDTO result = familyService.getFamilyById(familyId);

        // Assert
        assertNotNull(result);
        assertEquals(familyId, result.getId());
        assertEquals("Smith", result.getFamilyName());
        assertEquals("2025-03-14T10:00:00", result.getArrivalDateTime());
        assertEquals(5, result.getTableNumber());
        assertEquals(1, result.getOrders().size());
        assertEquals("Pizza", result.getOrders().get(0).getName());
        assertEquals(12.99, result.getOrders().get(0).getPrice());
        assertTrue(result.getOrders().get(0).isForChildren());
        assertEquals(2, result.getOrders().get(0).getQuantity());
        assertEquals("No onions", result.getOrders().get(0).getRemarks());
        assertEquals("Wachtend", result.getOrders().get(0).getStatus());

        verify(familyRepository, times(1)).findById(familyId);
        verify(orderRepository, times(1)).findByFamilyId(familyId);
        verify(orderDishesRepository, times(1)).findByOrderId(order.getId());
    }

    @Test
    public void testGetFamilyById_NotFound() {
        // Arrange
        when(familyRepository.findById(familyId)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> familyService.getFamilyById(familyId));
        assertEquals("Family not found", exception.getMessage());
        verify(familyRepository, times(1)).findById(familyId);
    }

    @Test
    public void testUpdateFamily() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        Family family = new Family(familyId, "Smith", "2025-03-14T10:00:00");
        family.setTableNumber(5);

        Order order = new Order();
        order.setId(UUID.randomUUID());

        Dish dish = new Dish(UUID.randomUUID(), "Pizza", 12.99, true, false, "");

        ChangeOrderRequest orderRequest = new ChangeOrderRequest();
        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dish.getId());
        dishOrderRequest.setQuantity(2);
        dishOrderRequest.setRemark("Extra cheese");
        orderRequest.setDish(List.of(dishOrderRequest));
        orderRequest.setTableNumber(10);

        OrderDishes orderDishes = new OrderDishes();
        orderDishes.setOrder(order);
        orderDishes.setDish(dish);
        orderDishes.setQuantity(2);
        orderDishes.setRemark("Extra cheese");

        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));
        when(orderRepository.findByFamilyId(familyId)).thenReturn(order);
        when(dishRepository.findById(dish.getId())).thenReturn(Optional.of(dish));
        when(orderDishesRepository.findByOrderIdAndDishId(order.getId(), dish.getId()))
                .thenReturn(Optional.of(orderDishes));
        when(orderDishesRepository.findByOrderId(order.getId())).thenReturn(List.of(orderDishes));

        // Act
        FamilyDTO updatedFamily = familyService.updateFamily(familyId, orderRequest);

        // Assert
        assertEquals(10, updatedFamily.getTableNumber());
        assertEquals(1, updatedFamily.getOrders().size());
        assertEquals("Pizza", updatedFamily.getOrders().get(0).getName());
        assertEquals(2, updatedFamily.getOrders().get(0).getQuantity());
    }

    @Test
    public void testUpdateFamily_FamilyNotFound() {
        // Arrange
        ChangeOrderRequest orderRequest = new ChangeOrderRequest();
        when(familyRepository.findById(familyId)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> familyService.updateFamily(familyId, orderRequest));
        assertEquals("Family not found", exception.getMessage());
        verify(familyRepository, times(1)).findById(familyId);
    }

    @Test
    public void testGetAllFamiliesEmptyList() {
        // Arrange
        when(familyRepository.findAll()).thenReturn(List.of());

        // Act
        List<FamilyDTO> families = familyService.getAllFamilies();

        // Assert
        assertTrue(families.isEmpty());
    }

    @Test
    public void testGetAllFamilies_NoOrders() {
        // Arrange
        Family family = new Family(UUID.randomUUID(), "Smith", "2025-03-14T10:00:00");
        Order order = new Order();
        order.setId(UUID.randomUUID());

        when(familyRepository.findAll()).thenReturn(List.of(family));
        when(orderRepository.findByFamilyId(family.getId())).thenReturn(order);
        when(orderDishesRepository.findByOrderId(order.getId())).thenReturn(List.of());

        // Act
        List<FamilyDTO> families = familyService.getAllFamilies();

        // Assert
        assertEquals(1, families.size());
        assertEquals("Smith", families.get(0).getFamilyName());
        assertTrue(families.get(0).getOrders().isEmpty());
    }

    @Test
    public void testGetFamiliesWithTalble_NoFamiliesWithTable() {
        // Arrange
        Family family = new Family(UUID.randomUUID(), "Smith", "2025-03-14T10:00:00");
        family.setTableNumber(0);

        when(familyRepository.findAll()).thenReturn(List.of(family));

        // Act
        List<FamilyWithTableNumberDTO> families = familyService.getFamiliesWithTalble();

        // Assert
        assertTrue(families.isEmpty());
    }

    @Test
    public void testUpdateFamily_DishNotFound() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        Family family = new Family(familyId, "Smith", "2025-03-14T10:00:00");
        Order order = new Order();
        order.setId(UUID.randomUUID());

        ChangeOrderRequest orderRequest = new ChangeOrderRequest();
        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(UUID.randomUUID());
        dishOrderRequest.setQuantity(2);
        orderRequest.setDish(List.of(dishOrderRequest));
        orderRequest.setTableNumber(10);

        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));
        when(orderRepository.findByFamilyId(familyId)).thenReturn(order);

        doThrow(new DishException("Gerecht niet gevonden"))
                .when(orderDishHelper).updateOrderDishes(any(Order.class), any(UpdateOrderRequest.class));

        DishException exception = assertThrows(DishException.class,
                () -> familyService.updateFamily(familyId, orderRequest));
        assertEquals("Gerecht niet gevonden", exception.getMessage());
    }

    @Test
    public void testUpdateFamily_RemoveDish() {
        // Arrange
        UUID familyId = UUID.randomUUID();
        Family family = new Family(familyId, "Smith", "2025-03-14T10:00:00");
        Order order = new Order();
        order.setId(UUID.randomUUID());

        Dish dish = new Dish(UUID.randomUUID(), "Pizza", 12.99, true, false, "");

        ChangeOrderRequest orderRequest = new ChangeOrderRequest();
        DishOrderRequest dishOrderRequest = new DishOrderRequest();
        dishOrderRequest.setDishId(dish.getId());
        dishOrderRequest.setQuantity(0); // Remove dish
        orderRequest.setDish(List.of(dishOrderRequest));
        orderRequest.setTableNumber(10);

        OrderDishes orderDishes = new OrderDishes();
        orderDishes.setOrder(order);
        orderDishes.setDish(dish);
        orderDishes.setQuantity(2);

        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));
        when(orderRepository.findByFamilyId(familyId)).thenReturn(order);
        when(dishRepository.findById(dish.getId())).thenReturn(Optional.of(dish));
        when(orderDishesRepository.findByOrderIdAndDishId(order.getId(), dish.getId()))
                .thenReturn(Optional.of(orderDishes));

        // Act
        FamilyDTO updatedFamily = familyService.updateFamily(familyId, orderRequest);

        // Assert
        assertEquals(10, updatedFamily.getTableNumber());
        assertTrue(updatedFamily.getOrders().isEmpty());
    }

    @Test
    public void testChangeTableNumber_Success() {
        // Arrange
        Family family = new Family();
        family.setId(familyId);
        family.setTableNumber(1);

        when(familyRepository.findById(familyId)).thenReturn(Optional.of(family));
        when(familyRepository.save(any(Family.class))).thenReturn(family);

        // Act
        String result = familyService.changeTableNumber(familyId, 5);

        // Assert
        assertEquals("Table number changed to 5", result);
        assertEquals(5, family.getTableNumber());
        verify(familyRepository, times(1)).findById(familyId);
        verify(familyRepository, times(1)).save(family);
    }

    @Test
    public void testChangeTableNumber_FamilyNotFound() {
        // Arrange
        when(familyRepository.findById(familyId)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> familyService.changeTableNumber(familyId, 5));
        assertEquals("Family not found", exception.getMessage());
        verify(familyRepository, times(1)).findById(familyId);
    }
}