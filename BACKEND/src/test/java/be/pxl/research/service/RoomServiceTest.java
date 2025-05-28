package be.pxl.research.service;

import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.api.response.KitchenOrderDTO;
import be.pxl.research.api.response.OrderDTO;
import be.pxl.research.api.response.OrderDetailsDTO;
import be.pxl.research.domain.*;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.KitchenOrderRepository;
import be.pxl.research.repository.OrderDishesRepository;
import be.pxl.research.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class RoomServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private KitchenOrderRepository kitchenOrderRepository;

    @Mock
    private OrderDishHelper orderDishHelper;

    @Mock
    private OrderDishesRepository orderDishesRepository;

    @InjectMocks
    private RoomService roomService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetOrder_Success() {
        UUID orderId = UUID.randomUUID();
        Order mockOrder = mock(Order.class);
        Family mockFamily = mock(Family.class);

        // Mocking the behavior of the order and its family
        when(orderRepository.findById(orderId)).thenReturn(Optional.of(mockOrder));
        when(mockOrder.getDishes()).thenReturn(new ArrayList<>());
        when(mockOrder.getFamily()).thenReturn(mockFamily);
        when(mockFamily.getFamilyName()).thenReturn("Test Family");
        when(mockFamily.getTableNumber()).thenReturn(1);
        when(mockFamily.getArrivalDateTime()).thenReturn(null); // Adjust if needed

        // Call the method under test
        OrderDetailsDTO result = roomService.getOrder(orderId);

        // Assertions
        assertNotNull(result);
        assertEquals("Test Family", result.getFamilyName());
        verify(orderRepository).findById(orderId);
    }

    @Test
    void testGetOrder_NotFound() {
        UUID orderId = UUID.randomUUID();
        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        assertThrows(DishException.class, () -> roomService.getOrder(orderId));
    }

    @Test
    void testGetOrder_OrderNotFound() {
        UUID orderId = UUID.randomUUID();
        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        assertThrows(DishException.class, () -> roomService.getOrder(orderId));
        verify(orderRepository).findById(orderId);
    }

    @Test
    void testGetOrder_LambdaExecution() {
        UUID orderId = UUID.randomUUID();
        Order mockOrder = mock(Order.class);
        Family mockFamily = mock(Family.class);

        // Mocking the behavior of the order and its family
        when(orderRepository.findById(orderId)).thenReturn(Optional.of(mockOrder));
        when(mockOrder.getFamily()).thenReturn(mockFamily);
        when(mockFamily.getFamilyName()).thenReturn("Test Family");
        when(mockFamily.getTableNumber()).thenReturn(1);
        when(mockFamily.getArrivalDateTime()).thenReturn(null); // Adjust if needed
        when(mockOrder.getDishes()).thenReturn(List.of()); // Mock empty dishes list

        // Call the method under test
        OrderDetailsDTO result = roomService.getOrder(orderId);

        // Assertions
        assertNotNull(result);
        assertEquals("Test Family", result.getFamilyName());
        assertEquals(1, result.getTableNumber());
        assertTrue(result.getOrders().isEmpty()); // Ensure dishes are empty
        verify(orderRepository).findById(orderId);
    }

    @Test
    void testGetOrders() {
        List<Order> mockOrders = new ArrayList<>();
        Order mockOrder = mock(Order.class);
        when(mockOrder.getFamily()).thenReturn(mock(Family.class));
        mockOrders.add(mockOrder);
        when(orderRepository.findAll()).thenReturn(mockOrders);

        List<OrderDTO> result = roomService.getOrders();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(orderRepository).findAll();
    }

    @Test
    void testGetOrders_NoOrders() {
        when(orderRepository.findAll()).thenReturn(new ArrayList<>());

        List<OrderDTO> result = roomService.getOrders();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(orderRepository).findAll();
    }

    @Test
    void testUpdateOrder_Success() {
        UUID familyId = UUID.randomUUID();
        UpdateOrderRequest updateOrderRequest = mock(UpdateOrderRequest.class);
        Order mockOrder = mock(Order.class);
        Family mockFamily = mock(Family.class);

        // Mocking the behavior of the order and its family
        when(orderRepository.findByFamilyId(familyId)).thenReturn(mockOrder);
        when(mockOrder.getFamily()).thenReturn(mockFamily);
        when(mockFamily.getFamilyName()).thenReturn("Test Family");
        when(mockFamily.getTableNumber()).thenReturn(1);

        // Mocking the behavior of the helper
        doNothing().when(orderDishHelper).updateOrderDishes(mockOrder, updateOrderRequest);

        // Mocking the save behavior
        when(orderRepository.save(mockOrder)).thenReturn(mockOrder);

        // Call the method under test
        OrderDetailsDTO result = roomService.updateOrder(familyId, updateOrderRequest);

        // Assertions
        assertNotNull(result);
        assertEquals("Test Family", result.getFamilyName());
        verify(orderDishHelper).updateOrderDishes(mockOrder, updateOrderRequest);
        verify(orderRepository, times(2)).findByFamilyId(familyId);
        verify(orderRepository).save(mockOrder);
    }

    @Test
    void testUpdateOrder_NotFound() {
        UUID familyId = UUID.randomUUID();
        UpdateOrderRequest updateOrderRequest = mock(UpdateOrderRequest.class);
        when(orderRepository.findByFamilyId(familyId)).thenReturn(null);

        assertThrows(DishException.class, () -> roomService.updateOrder(familyId, updateOrderRequest));
    }

    @Test
    void testUpdateOrder_OrderNotFound() {
        UUID familyId = UUID.randomUUID();
        UpdateOrderRequest updateOrderRequest = mock(UpdateOrderRequest.class);

        when(orderRepository.findByFamilyId(familyId)).thenReturn(null);

        assertThrows(DishException.class, () -> roomService.updateOrder(familyId, updateOrderRequest));
        verify(orderRepository).findByFamilyId(familyId);
    }

    @ParameterizedTest
    @CsvSource({
        "Orders sent to the kitchen",  // Case where orders are successfully sent
        "Orders sent to the kitchen", // Duplicate case for lambda execution
        "Orders sent to the kitchen"  // Another duplicate case for lambda execution
    })
    void testSendOrder(String expectedMessage) {
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        List<FamilyOrderDTO> familyOrderDTOList = List.of(familyOrderDTO);

        // Mocking the behavior of the order and its dishes
        when(kitchenOrderDTO.getSentOrders()).thenReturn(familyOrderDTOList);
        OrderDishes mockOrderDish = mock(OrderDishes.class);
        when(orderDishesRepository.findById(any())).thenReturn(Optional.of(mockOrderDish));

        // Call the method under test
        String result = roomService.sendOrder(kitchenOrderDTO);

        // Assertions
        assertEquals(expectedMessage, result);
        verify(orderDishesRepository).save(mockOrderDish);
        verify(kitchenOrderRepository).save(any(KitchenOrder.class));
    }

    @Test
    void testSendOrder_EmptyOrders() {
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        when(kitchenOrderDTO.getSentOrders()).thenReturn(new ArrayList<>());

        String result = roomService.sendOrder(kitchenOrderDTO);

        assertEquals("No orders sent to the kitchen", result);
    }

    @Test
    void testSendOrder_NoOrdersSent() {
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        when(kitchenOrderDTO.getSentOrders()).thenReturn(new ArrayList<>());

        String result = roomService.sendOrder(kitchenOrderDTO);

        assertEquals("No orders sent to the kitchen", result);
    }

    @Test
    void testSendOrder_AlreadySent() {
        // Mocking the KitchenOrderDTO and FamilyOrderDTO
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        List<FamilyOrderDTO> familyOrderDTOList = List.of(familyOrderDTO);

        // Mocking the behavior of the KitchenOrderDTO
        when(kitchenOrderDTO.getSentOrders()).thenReturn(familyOrderDTOList);

        // Mocking the OrderDishes object
        OrderDishes mockOrderDish = mock(OrderDishes.class);
        when(orderDishesRepository.findById(any())).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getStatus()).thenReturn(Status.PREPARING.getBeschrijving()); // Already sent status

        // Call the method under test
        String result = roomService.sendOrder(kitchenOrderDTO);

        // Assertions
        assertEquals("No orders sent to the kitchen", result); // Since all orders are already sent
        verify(orderDishesRepository).findById(any());
        verify(orderDishesRepository, never()).save(any(OrderDishes.class)); // Ensure no orders are saved
        verify(kitchenOrderRepository, never()).save(any(KitchenOrder.class)); // Ensure no kitchen order is saved
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, Orders separated and sent to the kitchen",  // Successful separation
            "10, 10, Invalid quantity to separate",             // Invalid quantity (equal to total)
            "5, 10, Invalid quantity to separate",              // Invalid quantity (greater than total)
            "0, 5, No orders to separate"                       // No orders available
    })
    void testSeperateOrder(int initialQuantity, int sendQuantity, String expectedMessage) {
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        UUID mockId = UUID.randomUUID();

        List<FamilyOrderDTO> familyOrderDTOList = initialQuantity > 0 ? List.of(familyOrderDTO) : new ArrayList<>();
        when(kitchenOrderDTO.getSentOrders()).thenReturn(familyOrderDTOList);

        if (initialQuantity > 0) {
            when(familyOrderDTO.getId()).thenReturn(mockId);
            when(familyOrderDTO.getStatus()).thenReturn("Wachtend");

            OrderDishes mockOrderDish = mock(OrderDishes.class);
            when(orderDishesRepository.findById(mockId)).thenReturn(Optional.of(mockOrderDish));
            when(mockOrderDish.getQuantity()).thenReturn(initialQuantity);
            when(mockOrderDish.getStatus()).thenReturn("Wachtend");

            if (sendQuantity == initialQuantity || sendQuantity > initialQuantity) {
                assertThrows(DishException.class, () -> roomService.seperateOrder(kitchenOrderDTO, sendQuantity), expectedMessage);
            } else {
                String result = roomService.seperateOrder(kitchenOrderDTO, sendQuantity);
                assertEquals(expectedMessage, result);
                verify(orderDishesRepository, times(2)).save(any(OrderDishes.class));
            }
        } else {
            String result = roomService.seperateOrder(kitchenOrderDTO, sendQuantity);
            assertEquals(expectedMessage, result);
        }
    }


    @Test
    void testSeperateOrder_Success() {
        // Arrange
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);

        UUID mockId = UUID.randomUUID();
        when(familyOrderDTO.getId()).thenReturn(mockId);
        when(familyOrderDTO.getStatus()).thenReturn("Wachtend");

        List<FamilyOrderDTO> familyOrderDTOList = List.of(familyOrderDTO);
        when(kitchenOrderDTO.getSentOrders()).thenReturn(familyOrderDTOList);

        OrderDishes mockOrderDish = mock(OrderDishes.class);
        when(orderDishesRepository.findById(mockId)).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getQuantity()).thenReturn(10);
        when(mockOrderDish.getStatus()).thenReturn("Wachtend");

        // Act
        String result = roomService.seperateOrder(kitchenOrderDTO, 5);

        // Assert
        assertEquals("Orders separated and sent to the kitchen", result);
        verify(orderDishesRepository, times(2)).save(any(OrderDishes.class));
    }


    @Test
    void testSeperateOrder_InvalidQuantity() {
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        List<FamilyOrderDTO> familyOrderDTOList = List.of(familyOrderDTO);
        when(kitchenOrderDTO.getSentOrders()).thenReturn(familyOrderDTOList);

        OrderDishes mockOrderDish = mock(OrderDishes.class);
        when(orderDishesRepository.findById(any())).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getQuantity()).thenReturn(5);

        assertThrows(DishException.class, () -> roomService.seperateOrder(kitchenOrderDTO, 10));
        verify(orderDishesRepository).findById(any());
    }

    @Test
    void testSeperateOrder_NoOrders() {
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        when(kitchenOrderDTO.getSentOrders()).thenReturn(new ArrayList<>());

        String result = roomService.seperateOrder(kitchenOrderDTO, 5);

        assertEquals("No orders to separate", result);
    }

    @Test
    void testSeperateOrder_AlreadySent() {
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        OrderDishes mockOrderDish = mock(OrderDishes.class);
        when(orderDishesRepository.findById(any())).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getStatus()).thenReturn("Verstuurd naar keuken");

        assertThrows(DishException.class, () -> roomService.seperateOrder(familyOrderDTO, 2));
        verify(orderDishesRepository).findById(any());
    }
    @Test
    void testSeperateOrderFamilyOrderDTO_ValidSeparation() {
        // Arrange
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        OrderDishes mockOrderDish = mock(OrderDishes.class);

        UUID dishId = UUID.randomUUID();

        when(familyOrderDTO.getId()).thenReturn(dishId);
        when(familyOrderDTO.getStatus()).thenReturn(Status.WAITING.getBeschrijving());

        when(orderDishesRepository.findById(dishId)).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getQuantity()).thenReturn(10);
        when(mockOrderDish.getStatus()).thenReturn(Status.WAITING.getBeschrijving());

        // Act
        String result = roomService.seperateOrder(familyOrderDTO, 5);

        // Assert
        assertEquals("Order separated", result);
        verify(orderDishesRepository, times(2)).save(any(OrderDishes.class));
    }


    @Test
    void testSeperateOrderFamilyOrderDTO_InvalidQuantity() {
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        OrderDishes mockOrderDish = mock(OrderDishes.class);

        when(orderDishesRepository.findById(familyOrderDTO.getId())).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getQuantity()).thenReturn(5);

        assertThrows(DishException.class, () -> roomService.seperateOrder(familyOrderDTO, 10));
        verify(orderDishesRepository).findById(familyOrderDTO.getId());
    }

    @Test
    void testSeperateOrderFamilyOrderDTO_AlreadySent() {
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        OrderDishes mockOrderDish = mock(OrderDishes.class);

        when(orderDishesRepository.findById(familyOrderDTO.getId())).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getStatus()).thenReturn("Verstuurd naar keuken");

        assertThrows(DishException.class, () -> roomService.seperateOrder(familyOrderDTO, 2));
        verify(orderDishesRepository).findById(familyOrderDTO.getId());
    }

    @Test
    void testGetAllOrders() {
        // Mocking an Order object and its associated Family and OrderDishes
        Order mockOrder = mock(Order.class);
        Family mockFamily = mock(Family.class);
        OrderDishes mockOrderDish = mock(OrderDishes.class);

        // Setting up the mock behavior
        when(mockOrder.getFamily()).thenReturn(mockFamily);
        when(mockFamily.getFamilyName()).thenReturn("Test Family");
        when(mockFamily.getTableNumber()).thenReturn(1);
        when(mockFamily.getArrivalDateTime()).thenReturn(null); // Adjust if needed
        when(mockOrder.getDishes()).thenReturn(List.of(mockOrderDish));
        when(mockOrderDish.getDish()).thenReturn(mock(Dish.class));

        // Mocking the repository to return a list of orders
        when(orderRepository.findAll()).thenReturn(List.of(mockOrder));

        // Call the method under test
        List<OrderDetailsDTO> result = roomService.getAllOrders();

        // Assertions
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Family", result.get(0).getFamilyName());
        verify(orderRepository).findAll();
    }

    @Test
    void testCreateNewOrderDetailsDTO() {
        Order mockOrder = mock(Order.class);
        Family mockFamily = mock(Family.class);
        OrderDishes mockOrderDish = mock(OrderDishes.class);

        when(mockOrder.getFamily()).thenReturn(mockFamily);
        when(mockFamily.getFamilyName()).thenReturn("Test Family");
        when(mockOrder.getDishes()).thenReturn(List.of(mockOrderDish));
        when(mockOrderDish.getDish()).thenReturn(mock(Dish.class));

        OrderDetailsDTO result = roomService.createNewOrderDetailsDTO(mockOrder);

        assertNotNull(result);
        assertEquals("Test Family", result.getFamilyName());
    }
    @Test
    void testSeperateOrder_StatusAlreadySent_ThrowsException() {
        // Arrange
        KitchenOrderDTO kitchenOrderDTO = mock(KitchenOrderDTO.class);
        FamilyOrderDTO familyOrderDTO = mock(FamilyOrderDTO.class);
        UUID orderId = UUID.randomUUID();
        when(familyOrderDTO.getId()).thenReturn(orderId);
        when(kitchenOrderDTO.getSentOrders()).thenReturn(List.of(familyOrderDTO));

        OrderDishes mockOrderDish = mock(OrderDishes.class);
        when(orderDishesRepository.findById(orderId)).thenReturn(Optional.of(mockOrderDish));
        when(mockOrderDish.getStatus()).thenReturn("Verstuurd naar keuken"); // STATUS_SENT_TO_KITCHEN

        // Act + Assert
        DishException exception = assertThrows(DishException.class,
                () -> roomService.seperateOrder(kitchenOrderDTO, 2));

        assertEquals("Bestelling is al verstuurd naar de keuken", exception.getMessage()); // of de daadwerkelijke constantwaarde
        verify(orderDishesRepository).findById(orderId);
        verify(orderDishesRepository, never()).save(any());
        verify(kitchenOrderRepository, never()).save(any());
    }

}