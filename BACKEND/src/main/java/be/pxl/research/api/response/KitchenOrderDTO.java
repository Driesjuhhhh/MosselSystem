package be.pxl.research.api.response;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

public class KitchenOrderDTO {
    private UUID id;
    private UUID familyId;
    private Timestamp timerStart;
    List<FamilyOrderDTO> sentOrders;

    public KitchenOrderDTO(UUID id, UUID familyId, Timestamp timerStart, List<FamilyOrderDTO> sentOrders) {
        this.id = id;
        this.familyId = familyId;
        this.timerStart = timerStart;
        this.sentOrders = sentOrders;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getFamilyId() {
        return familyId;
    }

    public void setFamilyId(UUID familyId) {
        this.familyId = familyId;
    }

    public Timestamp getTimerStart() {
        return timerStart;
    }

    public void setTimerStart(Timestamp timerStart) {
        this.timerStart = timerStart;
    }

    public List<FamilyOrderDTO> getSentOrders() {
        return sentOrders;
    }

    public void setSentOrders(List<FamilyOrderDTO> sentOrders) {
        this.sentOrders = sentOrders;
    }
}
