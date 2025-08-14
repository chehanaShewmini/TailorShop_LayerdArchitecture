package lk.ijse.tailorshop.dto.tm;

import javafx.beans.property.*;

public class InventoryTM {
    private final StringProperty itemId;
    private final StringProperty name;
    private final StringProperty description;
    private final IntegerProperty quantity;
    private final DoubleProperty unitPrice;


    public InventoryTM(String itemId, String name, String description, int quantity, double unitPrice) {
        this.itemId = new SimpleStringProperty(itemId);
        this.name = new SimpleStringProperty(name);
        this.description = new SimpleStringProperty(description);
        this.quantity = new SimpleIntegerProperty(quantity);
        this.unitPrice = new SimpleDoubleProperty(unitPrice);

    }

    // Property getters:
    public StringProperty itemIdProperty() { return itemId; }
    public StringProperty nameProperty() { return name; }
    public StringProperty descriptionProperty() { return description; }
    public IntegerProperty quantityProperty() { return quantity; }
    public DoubleProperty unitPriceProperty() { return unitPrice; }


    // Normal getters (optional, for other usage):
    public String getItemId() { return itemId.get(); }
    public String getName() { return name.get(); }
    public String getDescription() { return description.get(); }
    public int getQuantity() { return quantity.get(); }
    public double getUnitPrice() { return unitPrice.get(); }

}
