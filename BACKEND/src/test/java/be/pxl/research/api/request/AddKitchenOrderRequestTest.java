package be.pxl.research.api.request;

import be.pxl.research.api.response.FamilyOrderDTO;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class AddKitchenOrderRequestTest {

    @Test
    public void testConstructorAndGetters() {
        // Arrange
        UUID dishId1 = UUID.randomUUID();
        UUID dishId2 = UUID.randomUUID();
        UUID familyId = UUID.randomUUID();

        List<FamilyOrderDTO> familyOrders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pizza", 12.99, true, false, 2, 1, dishId1, "Extra cheese", "SENT"),
            FamilyOrderDTO.create(UUID.randomUUID(), "Burger", 8.99, false, false, 1, 1, dishId2, "No onions", "SENT")
        );

        // Act
        AddKitchenOrderRequest request = new AddKitchenOrderRequest(familyId, familyOrders);

        // Assert
        assertEquals(familyId, request.getFamilyId());
        assertEquals(familyOrders, request.getFamilyOrders());
    }

    @Test
    public void testSetters() {
        // Arrange
        AddKitchenOrderRequest request = new AddKitchenOrderRequest(null, null);

        UUID familyId = UUID.randomUUID();
        UUID dishId1 = UUID.randomUUID();
        List<FamilyOrderDTO> familyOrders = List.of(
            FamilyOrderDTO.create(UUID.randomUUID(), "Pasta", 10.99, false, false, 3, 1, dishId1, "Gluten-free", "SENT")
        );

        // Act
        request.setFamilyId(familyId);
        request.setFamilyOrders(familyOrders);

        // Assert
        assertEquals(familyId, request.getFamilyId());
        assertEquals(familyOrders, request.getFamilyOrders());
    }
}