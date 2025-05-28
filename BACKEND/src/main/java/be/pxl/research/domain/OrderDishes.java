package be.pxl.research.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "order_dishes")
public class OrderDishes {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "order_id", referencedColumnName = "id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "dish_id", referencedColumnName = "id")
    private Dish dish;

    private int quantity;
    private int done = 0;
    private String remark;
    private Status status;

    public OrderDishes() {
        this.status = Status.WAITING;
    }

    public OrderDishes(UUID id, Order order, Dish dish, int quantity, String remark) {
        this.id = id;
        this.order = order;
        this.dish = dish;
        this.quantity = quantity;
        this.remark = remark;
        this.status = Status.WAITING;
    }

    public int getDone() {
        return done;
    }

    public void setDone(int done) {
        int newDone = this.done + done;
        if (newDone >= 0 && newDone <= quantity) {
            this.done = newDone;
        }
        setStatus();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Dish getDish() {
        return dish;
    }

    public void setDish(Dish dish) {
        this.dish = dish;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getStatus() {
        return status != null ? status.getBeschrijving() : "Onbekende status";
    }
    public void setStatus(String string) {
        this.status = Status.fromBeschrijving(string);
    }

    public void setStatus() {
        if (quantity - done == 0) {
            setStatus("Klaar");
        } else {
            setStatus("Verstuurd naar keuken");
        }
    }
}
