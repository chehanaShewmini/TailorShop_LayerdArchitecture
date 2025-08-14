package lk.ijse.tailorshop.dto;

import java.io.Serializable;

public class EmployeeDto implements Serializable {
    private String employeeId;
    private String name;
    private String role;
    private String contact;
    private String address;

    public EmployeeDto() {
    }

    public EmployeeDto(String employeeId, String name, String role, String contact, String address) {
        this.employeeId = employeeId;
        this.name = name;
        this.role = role;
        this.contact = contact;
        this.address = address;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "employeeId='" + employeeId + '\'' +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", contact='" + contact + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
