package lk.ijse.tailorshop.dto.tm;

import javafx.beans.property.SimpleStringProperty;

public class EmployeeTM {
    private final SimpleStringProperty employeeId;
    private final SimpleStringProperty name;
    private final SimpleStringProperty role;
    private final SimpleStringProperty contact;
    private final SimpleStringProperty address;

    public EmployeeTM(String employeeId, String name, String role, String contact, String address) {
        this.employeeId = new SimpleStringProperty(employeeId);
        this.name = new SimpleStringProperty(name);
        this.role = new SimpleStringProperty(role);
        this.contact = new SimpleStringProperty(contact);
        this.address = new SimpleStringProperty(address);
    }

    public String getEmployeeId() {
        return employeeId.get();
    }

    public SimpleStringProperty employeeIdProperty() {
        return employeeId;
    }

    public String getName() {
        return name.get();
    }

    public SimpleStringProperty nameProperty() {
        return name;
    }

    public String getRole() {
        return role.get();
    }

    public SimpleStringProperty roleProperty() {
        return role;
    }

    public String getContact() {
        return contact.get();
    }

    public SimpleStringProperty contactProperty() {
        return contact;
    }

    public String getAddress() {
        return address.get();
    }

    public SimpleStringProperty addressProperty() {
        return address;
    }
}
