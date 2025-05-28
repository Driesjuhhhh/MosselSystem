package be.pxl.research.api.response;

public class OrderItemDTO {
    private String title;
    private double price;
    private int quantity;
    private String status;
    private String notes;

    // constructor + getters

    public OrderItemDTO(String title, double price, int quantity, String status, String notes) {
        this.title = title;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
        this.notes = notes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
