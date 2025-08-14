package lk.ijse.tailorshop.dto.tm;

import javafx.beans.property.*;

import java.time.LocalDate;

public class InventorySupplierTM {

    private final StringProperty transactionId;
    private final StringProperty itemId;
    private final StringProperty supplierId;
    private final IntegerProperty quantity;
    private final ObjectProperty<LocalDate> date;  // change from StringProperty to ObjectProperty<LocalDate>

    public InventorySupplierTM(String transactionId, String itemId, String supplierId, int quantity, LocalDate date) {
        this.transactionId = new SimpleStringProperty(transactionId);
        this.itemId = new SimpleStringProperty(itemId);
        this.supplierId = new SimpleStringProperty(supplierId);
        this.quantity = new SimpleIntegerProperty(quantity);
        this.date = new SimpleObjectProperty<>(date);  // Use ObjectProperty for LocalDate
    }

    public String getTransactionId() {
        return transactionId.get();
    }

    public StringProperty transactionIdProperty() {
        return transactionId;
    }

    public String getItemId() {
        return itemId.get();
    }

    public StringProperty itemIdProperty() {
        return itemId;
    }

    public String getSupplierId() {
        return supplierId.get();
    }

    public StringProperty supplierIdProperty() {
        return supplierId;
    }

    public int getQuantity() {
        return quantity.get();
    }

    public IntegerProperty quantityProperty() {
        return quantity;
    }

    public LocalDate getDate() {
        return date.get();
    }

    public ObjectProperty<LocalDate> dateProperty() {
        return date;
    }
}
