package lk.ijse.tailorshop.dto;

import java.io.Serializable;
import java.sql.Date;
import java.time.LocalDate;

public class InventorySupplierDto implements Serializable {
    private String transactionId;
    private String itemId;
    private String supplierId;
    private int quantity;
    private LocalDate date;

    public InventorySupplierDto() {
    }

    public InventorySupplierDto(String transactionId, String itemId, String supplierId, int quantity, LocalDate date) {
        this.transactionId = transactionId;
        this.itemId = itemId;
        this.supplierId = supplierId;
        this.quantity = quantity;
        this.date = date;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "InventorySupplierDto{" +
                "transactionId='" + transactionId + '\'' +
                ", itemId='" + itemId + '\'' +
                ", supplierId='" + supplierId + '\'' +
                ", quantity=" + quantity +
                ", date=" + date +
                '}';
    }
}
