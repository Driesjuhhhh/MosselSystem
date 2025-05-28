package be.pxl.research.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "family")
public class Family {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String familyName;
    private String arrivalDateTime;
    private LocalDateTime arrivedDateTime;
    private int tableNumber;


    @OneToOne(mappedBy = "family", cascade = CascadeType.PERSIST)
    private Order order;

    public Family() {
    }

    public Family(UUID id, String familyName, String arrivalDateTime) {
        this.id = id;
        this.familyName = familyName;
        this.arrivalDateTime = arrivalDateTime;
        
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public String getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(String arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }


    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        if (this.tableNumber == 0 && this.arrivedDateTime == null) {
            setArrivedDateTime(LocalDateTime.now());
        }
        this.tableNumber = tableNumber;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setArrivedDateTime(LocalDateTime arrivedDateTime) {
        this.arrivedDateTime = arrivedDateTime;
    }

    public LocalDateTime getArrivedDateTime() {
        return arrivedDateTime;
    }
}
