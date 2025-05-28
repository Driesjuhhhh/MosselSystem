package be.pxl.research.api.controller;

import be.pxl.research.api.controller.FamilyController;
import be.pxl.research.api.request.ChangeOrderRequest;
import be.pxl.research.api.response.FamilyDTO;
import be.pxl.research.api.response.FamilyWithTableNumberDTO;
import be.pxl.research.service.FamilyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class FamilyControllerTest {

    private FamilyService familyService;
    private FamilyController familyController;

    @BeforeEach
    public void setUp() {
        // Initialize the mocked FamilyService and the controller
        familyService = Mockito.mock(FamilyService.class);
        familyController = new FamilyController(familyService);
    }

    @Test
    public void testGetFamilies() {
        // Create sample FamilyDTO objects
        FamilyDTO family1 = new FamilyDTO(UUID.randomUUID(), "Smith", "2025-03-14T10:00:00", 5, null);
        FamilyDTO family2 = new FamilyDTO(UUID.randomUUID(), "Johnson", "2025-03-15T12:00:00", 10, null);

        // Mock the service method
        when(familyService.getAllFamilies()).thenReturn(Arrays.asList(family1, family2));

        // Call the controller method
        ResponseEntity<List<FamilyDTO>> response = familyController.getFamilies();

        // Verify the response
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(2, response.getBody().size());
        assertEquals("Smith", response.getBody().get(0).getFamilyName());
        assertEquals("Johnson", response.getBody().get(1).getFamilyName());

        // Verify that the service method was called once
        verify(familyService, times(1)).getAllFamilies();
    }
    @Test
    public void testGetFamiliesTable() {
        // Create sample FamilyDTO objects
        FamilyWithTableNumberDTO family1 = new FamilyWithTableNumberDTO(UUID.randomUUID(), "Smith", "2025-03-14T10:00:00", 5, null, LocalDateTime.now());
        // Mock the service method
        when(familyService.getFamiliesWithTalble()).thenReturn(Arrays.asList(family1));

        // Call the controller method
        ResponseEntity<List<FamilyWithTableNumberDTO>> response = familyController.getFamiliesWithTalble();

        // Verify the response
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("Smith", response.getBody().get(0).getFamilyName());

        // Verify that the service method was called once
        verify(familyService, times(1)).getFamiliesWithTalble();
    }

    @Test
    public void testGetFamilyById() {
        // Create a sample FamilyDTO object
        UUID familyId = UUID.randomUUID();
        FamilyDTO family = new FamilyDTO(familyId, "Smith", "2025-03-14T10:00:00", 5, null);

        // Mock the service method
        when(familyService.getFamilyById(familyId)).thenReturn(family);

        // Call the controller method
        ResponseEntity<FamilyDTO> response = familyController.getFamilyById(familyId);

        // Verify the response
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Smith", response.getBody().getFamilyName());
        assertEquals(familyId, response.getBody().getId());

        // Verify that the service method was called once
        verify(familyService, times(1)).getFamilyById(familyId);
    }

    @Test
    public void testUpdateFamilyById() {
        // Create a sample FamilyDTO object and ChangeOrderRequest
        UUID familyId = UUID.randomUUID();
        FamilyDTO updatedFamily = new FamilyDTO(familyId, "Smith", "2025-03-14T10:00:00", 6, null);
        ChangeOrderRequest changeOrderRequest = new ChangeOrderRequest();
        changeOrderRequest.setTableNumber(6);

        // Mock the service method
        when(familyService.updateFamily(familyId, changeOrderRequest)).thenReturn(updatedFamily);

        // Call the controller method
        ResponseEntity<FamilyDTO> response = familyController.updateFamilyById(familyId, changeOrderRequest);

        // Verify the response
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(6, response.getBody().getTableNumber());

        // Verify that the service method was called once
        verify(familyService, times(1)).updateFamily(familyId, changeOrderRequest);
    }
}