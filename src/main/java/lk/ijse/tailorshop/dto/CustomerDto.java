package lk.ijse.tailorshop.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class CustomerDto implements Serializable {
    private String customerId;
    private String name;
    private String contact;
    private String address;
    private LocalDate joinDate;

    // Constructor
    public CustomerDto(String customerId, String name, String contact, String address, LocalDate joinDate) {
        this.customerId = customerId;
        this.name = name;
        this.contact = contact;
        this.address = address;
        this.joinDate = joinDate;
    }

    // Getters and setters

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }
}
