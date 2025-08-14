package lk.ijse.tailorshop.dto;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.io.Serializable;

public class SupplierDto implements Serializable {
    private final StringProperty supplierId;
    private final StringProperty name;
    private final StringProperty contact;
    private final StringProperty email;
    private final StringProperty address;

    public SupplierDto(String supplierId, String name, String contact, String email, String address) {
        this.supplierId = new SimpleStringProperty(supplierId);
        this.name = new SimpleStringProperty(name);
        this.contact = new SimpleStringProperty(contact);
        this.email = new SimpleStringProperty(email);
        this.address = new SimpleStringProperty(address);
    }

    // Getters
    public String getSupplierId() {
        return supplierId.get();
    }

    public String getName() {
        return name.get();
    }

    public String getContact() {
        return contact.get();
    }

    public String getEmail() {
        return email.get();
    }

    public String getAddress() {
        return address.get();
    }

    // Setters
    public void setSupplierId(String supplierId) {
        this.supplierId.set(supplierId);
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setContact(String contact) {
        this.contact.set(contact);
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public void setAddress(String address) {
        this.address.set(address);
    }

    // Property getters (for TableView binding)
    public StringProperty supplierIdProperty() {
        return supplierId;
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty contactProperty() {
        return contact;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public StringProperty addressProperty() {
        return address;
    }
}
