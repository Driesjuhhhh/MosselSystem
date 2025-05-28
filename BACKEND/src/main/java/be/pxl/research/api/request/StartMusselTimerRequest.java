package be.pxl.research.api.request;

import java.sql.Timestamp;
import java.util.UUID;

public class StartMusselTimerRequest {
    private UUID kitchenOrderId;
    private int musselAmount;
    private Timestamp musselTimerStart; // <-- toevoegen

    public StartMusselTimerRequest(UUID kitchenOrderId, int musselAmount, Timestamp musselTimerStart) {
        this.kitchenOrderId = kitchenOrderId;
        this.musselAmount = musselAmount;
        this.musselTimerStart = musselTimerStart;
    }

    public StartMusselTimerRequest() {
    }

    public UUID getKitchenOrderId() {
        return kitchenOrderId;
    }

    public void setKitchenOrderId(UUID kitchenOrderId) {
        this.kitchenOrderId = kitchenOrderId;
    }

    public int getMusselAmount() {
        return musselAmount;
    }

    public void setMusselAmount(int musselAmount) {
        this.musselAmount = musselAmount;
    }

    public Timestamp getMusselTimerStart() {
        return musselTimerStart;
    }

    public void setMusselTimerStart(Timestamp musselTimerStart) {
        this.musselTimerStart = musselTimerStart;
    }
}
