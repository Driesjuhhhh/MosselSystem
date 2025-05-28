package be.pxl.research.api.response;

import java.util.UUID;

public class OrderDTO {
    private UUID id;
    private String familyName;
    private double totalCost;
    private double amountPaid;

    public OrderDTO(UUID id, String familyName, double totalCost, double amountPaid) {
        this.id = id;
        this.familyName = familyName;
        this.totalCost = totalCost;
        this.amountPaid = amountPaid;
    }

    public UUID getId() {
        return id;
    }

    public String getFamilyName() {
        return familyName;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public double getAmountPaid() {
        return amountPaid;
    }
}
