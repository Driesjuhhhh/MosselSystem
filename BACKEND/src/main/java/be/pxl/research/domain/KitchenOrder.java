package be.pxl.research.domain;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "kitchen_orders")
public class KitchenOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private UUID familyId;
    private Timestamp timerStart;

    // Nieuwe variabele voor musselTimerStart
    private Timestamp musselTimerStart;
    private int musselAmount;
    @OneToMany(mappedBy = "kitchenOrder",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER,      //  ← change
            orphanRemoval = true)
    private List<FamilyOrder> familyOrders = new ArrayList<>();

    public KitchenOrder(UUID familyId, Timestamp timerStart, Timestamp musselTimerStart, List<FamilyOrder> sentOrders, int musselAmount) {
        this.familyId = familyId;
        this.timerStart = timerStart;
        this.musselTimerStart = musselTimerStart;
        this.familyOrders = sentOrders;
        this.musselAmount = musselAmount;
    }

    public KitchenOrder() {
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

    public Timestamp getMusselTimerStart() {
        return musselTimerStart;
    }

    public void setMusselTimerStart(Timestamp musselTimerStart) {
        this.musselTimerStart = musselTimerStart;
    }
    @OneToMany(mappedBy = "kitchenOrder",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER,
            orphanRemoval = true)
    public List<FamilyOrder> getSentOrders() {
        return familyOrders;
    }

    public void setSentOrders(List<FamilyOrder> sentOrders) {
        this.familyOrders = sentOrders;
    }
    public int getMusselAmount() {
        return musselAmount;
    }

    public void setMusselAmount(int musselAmount) {
        this.musselAmount = musselAmount;
    }

    public List<FamilyOrder> getFamilyOrders() {
        return familyOrders;
    }

    public void setFamilyOrders(List<FamilyOrder> familyOrders) {
        this.familyOrders = familyOrders;
    }

}
