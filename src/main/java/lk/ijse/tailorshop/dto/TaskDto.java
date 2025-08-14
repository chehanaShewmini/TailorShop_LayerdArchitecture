package lk.ijse.tailorshop.dto;

import java.io.Serializable;

public class TaskDto implements Serializable {
    private String taskId;
    private String orderId;
    private String clothingItem;
    private String employeeId;
    private String status;
    private String notes;

    public TaskDto() {}

    public TaskDto(String taskId, String orderId, String clothingItem, String employeeId, String status, String notes) {
        this.taskId = taskId;
        this.orderId = orderId;
        this.clothingItem = clothingItem;
        this.employeeId = employeeId;
        this.status = status;
        this.notes = notes;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getClothingItem() {
        return clothingItem;
    }

    public void setClothingItem(String clothingItem) {
        this.clothingItem = clothingItem;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
