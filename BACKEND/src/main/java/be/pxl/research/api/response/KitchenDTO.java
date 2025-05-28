package be.pxl.research.api.response;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

public class KitchenDTO {
    private UUID id;
    private int tableNumber;
    private String familyName;
    private Timestamp timerStart;
    private String formattedTime;
    private Timestamp musselTimerStart;
    private int musselAmount;
    private List<FamilyOrderDTO> sentOrders;

    private KitchenDTO(Builder builder) {
        this.id = builder.id;
        this.tableNumber = builder.tableNumber;
        this.familyName = builder.familyName;
        this.timerStart = builder.timerStart;
        this.formattedTime = builder.formattedTime;
        this.musselTimerStart = builder.musselTimerStart;
        this.musselAmount = builder.musselAmount;
        this.sentOrders = builder.sentOrders;
    }

    public static class Builder {
        private UUID id;
        private int tableNumber;
        private String familyName;
        private Timestamp timerStart;
        private String formattedTime;
        private Timestamp musselTimerStart;
        private int musselAmount;
        private List<FamilyOrderDTO> sentOrders;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder tableNumber(int tableNumber) {
            this.tableNumber = tableNumber;
            return this;
        }

        public Builder familyName(String familyName) {
            this.familyName = familyName;
            return this;
        }

        public Builder timerStart(Timestamp timerStart) {
            this.timerStart = timerStart;
            return this;
        }

        public Builder formattedTime(String formattedTime) {
            this.formattedTime = formattedTime;
            return this;
        }

        public Builder musselTimerStart(Timestamp musselTimerStart) {
            this.musselTimerStart = musselTimerStart;
            return this;
        }

        public Builder musselAmount(int musselAmount) {
            this.musselAmount = musselAmount;
            return this;
        }

        public Builder sentOrders(List<FamilyOrderDTO> sentOrders) {
            this.sentOrders = sentOrders;
            return this;
        }

        public KitchenDTO build() {
            return new KitchenDTO(this);
        }
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public String getFamilyName() {
        return familyName;
    }

    public Timestamp getTimerStart() {
        return timerStart;
    }

    public String getFormattedTime() {
        return formattedTime;
    }

    public Timestamp getMusselTimerStart() {
        return musselTimerStart;
    }

    public int getMusselAmount() {
        return musselAmount;
    }

    public List<FamilyOrderDTO> getSentOrders() {
        return sentOrders;
    }
}

