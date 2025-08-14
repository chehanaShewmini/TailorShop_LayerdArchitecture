package lk.ijse.tailorshop.dto.tm;

public class CustomerTM {
    private String customerId;
    private String name;
    private String contact;
    private String address;
    private String joinDate;  // keep as String for table display

    public CustomerTM(String customerId, String name, String contact, String address, String joinDate) {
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

    public String getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }
}
