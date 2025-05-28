package be.pxl.research.service;

import be.pxl.research.api.request.AddDateRequest;
import be.pxl.research.api.request.ChangeDishRequest;
import be.pxl.research.api.request.CreateDishRequests;
import be.pxl.research.api.response.DateDTO;
import be.pxl.research.api.response.DishDTO;
import be.pxl.research.domain.Date;
import be.pxl.research.domain.Dish;
import be.pxl.research.exceptions.DishException;
import be.pxl.research.repository.DateRepository;
import be.pxl.research.repository.DishRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AdminServiceTest {

    @Mock
    private DishRepository dishRepository;

    @Mock
    private DateRepository dateRepository;

    @InjectMocks
    private AdminService adminService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testUpdateDish_Success() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        ChangeDishRequest request = new ChangeDishRequest();
        request.setName("Updated Dish");
        request.setPrice(15.99);
        request.setForChildren(true);
        request.setConsumptionBon(false);

        Dish dish = new Dish(dishId, "Old Dish", 10.99, false, true, "");
        when(dishRepository.existsById(dishId)).thenReturn(true);
        when(dishRepository.findById(dishId)).thenReturn(Optional.of(dish));
        when(dishRepository.save(any(Dish.class))).thenReturn(dish);

        // Act
        DishDTO result = adminService.updateDish(dishId, request);

        // Assert
        assertNotNull(result);
        assertEquals("Updated Dish", result.getName());
        verify(dishRepository, times(1)).save(dish);
    }

    @Test
    public void testUpdateDish_NotFound() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        ChangeDishRequest request = new ChangeDishRequest();
        when(dishRepository.existsById(dishId)).thenReturn(false);

        // Act & Assert
        assertThrows(DishException.class, () -> adminService.updateDish(dishId, request));
    }

    @Test
    public void testAddDish() {
        // Arrange
        CreateDishRequests request = new CreateDishRequests();
        request.setName("New Dish");
        request.setPrice(12.99);
        request.setForChildren(false);
        request.setConsumptionBon(true);

        Dish dish = new Dish(UUID.randomUUID(), "New Dish", 12.99, false, true, "");
        when(dishRepository.save(any(Dish.class))).thenReturn(dish);

        // Act
        DishDTO result = adminService.addDish(request);

        // Assert
        assertNotNull(result);
        assertEquals("New Dish", result.getName());
        verify(dishRepository, times(1)).save(any(Dish.class));
    }

    @Test
    public void testAddDish_Success() {
        // Arrange
        CreateDishRequests request = new CreateDishRequests();
        request.setName("New Dish");
        request.setPrice(12.99);
        request.setForChildren(false);
        request.setConsumptionBon(true);

        Dish dish = new Dish(UUID.randomUUID(), "New Dish", 12.99, false, true, "");
        when(dishRepository.save(any(Dish.class))).thenReturn(dish);

        // Act
        DishDTO result = adminService.addDish(request);

        // Assert
        assertNotNull(result);
        assertEquals("New Dish", result.getName());
        verify(dishRepository, times(1)).save(any(Dish.class));
    }

    @Test
    public void testDeleteDish_Success() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        when(dishRepository.existsById(dishId)).thenReturn(true);

        // Act
        adminService.deleteDish(dishId);

        // Assert
        verify(dishRepository, times(1)).deleteById(dishId);
    }

    @Test
    public void testDeleteDish_NotFound() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        when(dishRepository.existsById(dishId)).thenReturn(false);

        // Act & Assert
        assertThrows(DishException.class, () -> adminService.deleteDish(dishId));
    }

    @Test
    public void testDeleteDish_DishNotFound() {
        // Arrange
        UUID dishId = UUID.randomUUID();
        when(dishRepository.existsById(dishId)).thenReturn(false);

        // Act & Assert
        assertThrows(DishException.class, () -> adminService.deleteDish(dishId));
        verify(dishRepository, times(1)).existsById(dishId);
        verify(dishRepository, times(0)).deleteById(dishId);
    }

    @Test
    public void testAddDate() {
        // Arrange
        AddDateRequest request = new AddDateRequest( LocalDateTime.now());


        Date date = new Date(request.getId(), request.getDate());
        when(dateRepository.save(any(Date.class))).thenReturn(date);

        // Act
        DateDTO result = adminService.addDate(request);

        // Assert
        assertNotNull(result);
        assertEquals(request.getId(), result.getId());
        verify(dateRepository, times(1)).save(any(Date.class));
    }

    @Test
    public void testRemoveDate_Success() {
        // Arrange
        UUID dateId = UUID.randomUUID();
        when(dateRepository.existsById(dateId)).thenReturn(true);

        // Act
        adminService.removeDate(dateId);

        // Assert
        verify(dateRepository, times(1)).deleteById(dateId);
    }

    @Test
    public void testRemoveDate_DateNotFound() {
        // Arrange
        UUID dateId = UUID.randomUUID();
        when(dateRepository.existsById(dateId)).thenReturn(false);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> adminService.removeDate(dateId));
        verify(dateRepository, times(1)).existsById(dateId);
        verify(dateRepository, times(0)).deleteById(dateId);
    }

    @Test
    public void testChangeDate_Success() {
        // Arrange
        UUID dateId = UUID.randomUUID();
        LocalDateTime newDate = LocalDateTime.now().plusDays(1);

        Date date = new Date(dateId, LocalDateTime.now());
        when(dateRepository.findById(dateId)).thenReturn(Optional.of(date));
        when(dateRepository.save(any(Date.class))).thenReturn(date);

        // Act
        DateDTO result = adminService.changeDate(dateId, newDate);

        // Assert
        assertNotNull(result);
        assertEquals(dateId, result.getId());
        assertEquals(newDate, result.getDate());
        verify(dateRepository, times(1)).save(date);
    }

    @Test
    public void testChangeDate_DateNotFound() {
        // Arrange
        UUID dateId = UUID.randomUUID();
        LocalDateTime newDate = LocalDateTime.now().plusDays(1);

        when(dateRepository.findById(dateId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> adminService.changeDate(dateId, newDate));
        verify(dateRepository, times(1)).findById(dateId);
        verify(dateRepository, times(0)).save(any(Date.class));
    }
}