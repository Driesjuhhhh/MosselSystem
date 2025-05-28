package be.pxl.research.api.request;


import java.util.UUID;

public class UpdateKitchenOrderRequest {
    private UUID familyOrderId;
    private int prepared;

    public UUID getFamilyOrderId() {
        return familyOrderId;
    }

    public void setFamilyOrderId(UUID familyOrderId) {
        this.familyOrderId = familyOrderId;
    }

    public int getPrepared() {
        return prepared;
    }

    public void setPrepared(int prepared) {
        this.prepared = prepared;
    }
}
