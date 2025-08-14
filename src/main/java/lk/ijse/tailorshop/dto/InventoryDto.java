package lk.ijse.tailorshop.dto;

import java.io.Serializable;

public class InventoryDto implements Serializable {
    private String itemId;
    private String name;
    private String description;
    private int quantity;
    private double unitPrice;


    public InventoryDto() {
    }

    public InventoryDto(String itemId, String name, String description, int quantity, double unitPrice) {
        this.itemId = itemId;
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;

    }

    // Getters and Setters
    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }


}
