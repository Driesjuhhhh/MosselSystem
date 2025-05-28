package be.pxl.research.domain;

import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private double totalCost;
    private double amountPaid;

    @ManyToOne
    @JoinColumn(name = "family_id", referencedColumnName = "id")
    private Family family;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<OrderDishes> dishes;

    public Order() {
    }

    public Order(UUID id) {
        this.id = id;
        setTotalCost();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public double getTotalCost() {
        setTotalCost();
        return totalCost;
    }

    public void setTotalCost() {
        if (dishes == null) {
            this.totalCost = 0;
            return;
        }

        this.totalCost = dishes.stream()
                .mapToDouble(d -> d.getDish().getPrice() * d.getQuantity())
                .sum();
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public Family getFamily() {
        return family;
    }

    public void setFamily(Family family) {
        this.family = family;
    }

    public List<OrderDishes> getDishes() {
        return dishes;
    }

    public void setDishes(List<OrderDishes> dishes) {
        this.dishes = dishes;
    }
    
}
