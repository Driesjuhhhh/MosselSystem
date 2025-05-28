package be.pxl.research.api.controller;

import be.pxl.research.api.request.UpdateOrderRequest;
import be.pxl.research.api.response.FamilyDTO;
import be.pxl.research.api.response.KitchenOrderDTO;
import be.pxl.research.api.response.OrderDetailsDTO;
import be.pxl.research.api.response.FamilyOrderDTO;
import be.pxl.research.service.FamilyService;
import be.pxl.research.service.OrderService;
import be.pxl.research.service.RoomService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RoomControllerTest {

    @Mock
    private RoomService roomService;

    @Mock
    private FamilyService familyService;

    @Mock
    private OrderService orderService;

    @InjectMocks
    private RoomController roomController;

    private UUID familyId;
    private UUID dishId;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        familyId = UUID.randomUUID();
        dishId = UUID.randomUUID();
    }

    @Test
    public void testGetFamilyById_Success() {
        // Arrange
        FamilyDTO familyDTO = new FamilyDTO();
        familyDTO.setId(familyId);
        familyDTO.setFamilyName("Smith");

        when(familyService.getFamilyById(familyId)).thenReturn(familyDTO);

        // Act
        ResponseEntity<FamilyDTO> response = roomController.getFamilyById(familyId);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(familyId, response.getBody().getId());
        assertEquals("Smith", response.getBody().getFamilyName());

        verify(familyService, times(1)).getFamilyById(familyId);
    }

    @Test
    public void testGetFamilyById_NotFound() {
        // Arrange
        when(familyService.getFamilyById(familyId)).thenThrow(new RuntimeException("Family not found"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> roomController.getFamilyById(familyId));
        assertEquals("Family not found", exception.getMessage());

        verify(familyService, times(1)).getFamilyById(familyId);
    }

    @Test
    public void testGetAllOrders_Success() {
        // Arrange
        OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO();
        orderDetailsDTO.setId(UUID.randomUUID());
        orderDetailsDTO.setFamilyName("Smith");

        when(roomService.getAllOrders()).thenReturn(List.of(orderDetailsDTO));

        // Act
        ResponseEntity<List<OrderDetailsDTO>> response = roomController.getAllOrders();

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("Smith", response.getBody().get(0).getFamilyName());

        verify(roomService, times(1)).getAllOrders();
    }

    @Test
    public void testGetAllOrders_EmptyList() {
        // Arrange
        when(roomService.getAllOrders()).thenReturn(Collections.emptyList());

        // Act
        ResponseEntity<List<OrderDetailsDTO>> response = roomController.getAllOrders();

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());

        verify(roomService, times(1)).getAllOrders();
    }

    @Test
    public void testTestEndpoint() {
        // Act
        ResponseEntity<String> response = roomController.test();

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Test", response.getBody());
    }

    @Test
    public void testChangeTableNumber_Success() {
        // Arrange
        int tableNumber = 5;
        String expectedResponse = "Table number changed successfully";

        when(familyService.changeTableNumber(familyId, tableNumber)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<String> response = roomController.changeTableNumber(familyId, tableNumber);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(expectedResponse, response.getBody());

        verify(familyService, times(1)).changeTableNumber(familyId, tableNumber);
    }

    @Test
    public void testChangeTableNumber_Failure() {
        // Arrange
        int tableNumber = 5;
        when(familyService.changeTableNumber(familyId, tableNumber)).thenThrow(new RuntimeException("Table number change failed"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> roomController.changeTableNumber(familyId, tableNumber));
        assertEquals("Table number change failed", exception.getMessage());

        verify(familyService, times(1)).changeTableNumber(familyId, tableNumber);
    }

    @Test
    public void testEditRemarks_Success() {
        // Arrange
        String remarks = "No onions";
        String expectedResponse = "Remarks updated successfully";

        when(orderService.editRemarks(familyId, dishId, remarks)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<String> response = roomController.editRemarks(familyId, dishId, remarks);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(expectedResponse, response.getBody());

        verify(orderService, times(1)).editRemarks(familyId, dishId, remarks);
    }

    @Test
    public void testEditRemarks_Failure() {
        // Arrange
        String remarks = "No onions";

        when(orderService.editRemarks(familyId, dishId, remarks)).thenThrow(new RuntimeException("Edit remarks failed"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> roomController.editRemarks(familyId, dishId, remarks));
        assertEquals("Edit remarks failed", exception.getMessage());

        verify(orderService, times(1)).editRemarks(familyId, dishId, remarks);
    }

    @Test
    public void testSendOrder_Success() {
        // Arrange
        KitchenOrderDTO kitchenOrderDTO = new KitchenOrderDTO(UUID.randomUUID(), familyId, null, List.of());
        String expectedResponse = "Order sent to the kitchen";

        when(roomService.sendOrder(kitchenOrderDTO)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<String> response = roomController.sendOrder(kitchenOrderDTO);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(expectedResponse, response.getBody());

        verify(roomService, times(1)).sendOrder(kitchenOrderDTO);
    }

    @Test
    public void testSendOrder_Failure() {
        // Arrange
        KitchenOrderDTO kitchenOrderDTO = new KitchenOrderDTO(UUID.randomUUID(), familyId, null, List.of());

        when(roomService.sendOrder(kitchenOrderDTO)).thenThrow(new RuntimeException("Send order failed"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> roomController.sendOrder(kitchenOrderDTO));
        assertEquals("Send order failed", exception.getMessage());

        verify(roomService, times(1)).sendOrder(kitchenOrderDTO);
    }

    @Test
    public void testUpdateOrder_Success() {
        // Arrange
        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();
        OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO();
        orderDetailsDTO.setId(UUID.randomUUID());
        orderDetailsDTO.setFamilyName("Smith");

        when(roomService.updateOrder(familyId, updateOrderRequest)).thenReturn(orderDetailsDTO);

        // Act
        ResponseEntity<?> response = roomController.updateOrder(familyId, updateOrderRequest);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(orderDetailsDTO, response.getBody());

        verify(roomService, times(1)).updateOrder(familyId, updateOrderRequest);
    }

    @Test
    public void testUpdateOrder_Failure() {
        // Arrange
        UpdateOrderRequest updateOrderRequest = new UpdateOrderRequest();

        when(roomService.updateOrder(familyId, updateOrderRequest)).thenThrow(new RuntimeException("Update order failed"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> roomController.updateOrder(familyId, updateOrderRequest));
        assertEquals("Update order failed", exception.getMessage());

        verify(roomService, times(1)).updateOrder(familyId, updateOrderRequest);
    }

    @Test
    public void testSeperateOrder_Success() {
        // Arrange
        FamilyOrderDTO familyOrderDTO = FamilyOrderDTO.create(
                UUID.randomUUID(),
                "Pizza",
                12.99,
                true,
                false,
                2,
                1,
                dishId,
                "No onions",
                "Pending"
        );
        int sendQuantity = 1;
        String expectedResponse = "Order separated";

        when(roomService.seperateOrder(familyOrderDTO, sendQuantity)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<String> response = roomController.seperateOrder(familyOrderDTO, sendQuantity);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(expectedResponse, response.getBody());

        verify(roomService, times(1)).seperateOrder(familyOrderDTO, sendQuantity);
    }

    @Test
    public void testSeperateOrder_Failure() {
        // Arrange
        UUID dishId1 = UUID.randomUUID();
        FamilyOrderDTO familyOrderDTO = FamilyOrderDTO.create(
                UUID.randomUUID(),
                "Pizza",
                12.99,
                true,
                false,
                2,
                1,
                dishId1,
                "No onions",
                "Pending"
        );
        int sendQuantity = 1;

        when(roomService.seperateOrder(familyOrderDTO, sendQuantity)).thenThrow(new RuntimeException("Separation failed"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> roomController.seperateOrder(familyOrderDTO, sendQuantity));
        assertEquals("Separation failed", exception.getMessage());

        verify(roomService, times(1)).seperateOrder(familyOrderDTO, sendQuantity);
    }
}