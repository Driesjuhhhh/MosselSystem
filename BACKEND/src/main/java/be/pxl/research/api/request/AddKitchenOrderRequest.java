package be.pxl.research.api.request;

import be.pxl.research.api.response.FamilyOrderDTO;

import java.util.List;
import java.util.UUID;

public class AddKitchenOrderRequest {
    private UUID familyId;
    List<FamilyOrderDTO> familyOrders;

    public AddKitchenOrderRequest(UUID familyId, List<FamilyOrderDTO> familyOrders) {
        this.familyId = familyId;
        this.familyOrders = familyOrders;
    }

    public UUID getFamilyId() {
        return familyId;
    }

    public void setFamilyId(UUID familyId) {
        this.familyId = familyId;
    }

    public List<FamilyOrderDTO> getFamilyOrders() {
        return familyOrders;
    }

    public void setFamilyOrders(List<FamilyOrderDTO> familyOrders) {
        this.familyOrders = familyOrders;
    }

}
