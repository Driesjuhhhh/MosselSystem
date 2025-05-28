package be.pxl.research.api.controller;

import be.pxl.research.api.request.AddDateRequest;
import be.pxl.research.api.request.ChangeDateRequest;
import be.pxl.research.api.request.ChangeDishRequest;
import be.pxl.research.api.request.CreateDishRequests;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.api.response.DishDTO;
import be.pxl.research.service.AdminService;
import be.pxl.research.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AdminControllerTest {

    @Mock
    private OrderService orderService;

    @Mock
    private AdminService adminService;

    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllDishes() {
        // Arrange
        DishDTO dish1 = new DishDTO(null, "Dish 1", 10.0, false, false, null);
        DishDTO dish2 = new DishDTO(null, "Dish 2", 5.0, false, false, null);
        List<DishDTO> mockDishes = Arrays.asList(dish1, dish2);

        when(orderService.getDishes()).thenReturn(mockDishes);

        // Act
        ResponseEntity<List<DishDTO>> response = adminController.getAllDishes();

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockDishes, response.getBody());
        verify(orderService, times(1)).getDishes();
    }

    @Test
    void testUpdateDish() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        ChangeDishRequest updatedDish = new ChangeDishRequest(dishId, "Updated Dish", 15.0, true, false);
        DishDTO mockDishDTO = new DishDTO(dishId, "Updated Dish", 15.0, true, false, "");
        when(adminService.updateDish(dishId, updatedDish)).thenReturn(mockDishDTO);

        // Act
        ResponseEntity<DishDTO> response = adminController.updateDish(dishId, updatedDish);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockDishDTO, response.getBody());
        verify(adminService, times(1)).updateDish(dishId, updatedDish);
    }

    @Test
    void testAddDish() {
        // Arrange
        CreateDishRequests newDish = new CreateDishRequests(null, "New Dish", 20.0, false, true);
        DishDTO mockDishDTO = new DishDTO(null, "New Dish", 20.0, false, true, "");
        when(adminService.addDish(newDish)).thenReturn(mockDishDTO);

        // Act
        ResponseEntity<DishDTO> response = adminController.addDish(newDish);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockDishDTO, response.getBody());
        verify(adminService, times(1)).addDish(newDish);
    }

    @Test
    void testDeleteDish() {
        // Arrange
        UUID dishId = UUID.randomUUID();

        // Act
        ResponseEntity<Void> response = adminController.deleteDish(dishId);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        verify(adminService, times(1)).deleteDish(dishId);
    }

    @Test
    void testChangeDate() {
        // Arrange
        UUID dateId = UUID.randomUUID();
        ChangeDateRequest changeDateRequest = new ChangeDateRequest(LocalDateTime.now().plusDays(1));
        DateDTO mockUpdatedDate = new DateDTO(dateId, LocalDateTime.now().plusDays(1));
        when(adminService.changeDate(eq(dateId), any(LocalDateTime.class))).thenReturn(mockUpdatedDate);

        // Act
        ResponseEntity<DateDTO> response = adminController.changeDate(dateId, changeDateRequest);

        // Assert
        assertEquals(200, response.getStatusCode().value());
        assertEquals(mockUpdatedDate, response.getBody());
        verify(adminService, times(1)).changeDate(eq(dateId), any(LocalDateTime.class));
    }

    @Test
    void testRemoveDate() {
        // Arrange
        UUID dateId = UUID.randomUUID();

        // Act
        ResponseEntity<Void> response = adminController.removeDate(dateId);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        verify(adminService, times(1)).removeDate(dateId);
    }

    @Test
    void testGetDates() {
        // Arrange
        DateDTO date1 = new DateDTO(UUID.randomUUID(), LocalDateTime.now());
        DateDTO date2 = new DateDTO(UUID.randomUUID(), LocalDateTime.now());
        List<DateDTO> mockDates = Arrays.asList(date1, date2);

        when(orderService.getDates()).thenReturn(mockDates);

        // Act
        ResponseEntity<List<DateDTO>> response = adminController.getDates();

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockDates, response.getBody());
        verify(orderService, times(1)).getDates();
    }

    @Test
    void testAddDate() {
        // Arrange
        UUID dateId = UUID.randomUUID();
        LocalDateTime dateTime = LocalDateTime.of(2025, 3, 12, 10, 0);
        AddDateRequest addDateRequest = new AddDateRequest(dateTime);
        DateDTO mockDateDTO = new DateDTO(dateId, dateTime);

        when(adminService.addDate(addDateRequest)).thenReturn(mockDateDTO);

        // Act
        ResponseEntity<DateDTO> response = adminController.addDate(addDateRequest);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockDateDTO, response.getBody());
        verify(adminService, times(1)).addDate(addDateRequest);
    }

}
