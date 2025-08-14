package lk.ijse.tailorshop.dto;
import java.io.Serializable;
import java.time.LocalDate;

public class PaymentDto implements Serializable {
    private String paymentId;
    private String orderId;
    private double paidAmount;
    private LocalDate paymentDate;
    private String method;
    private String type;

    // Constructor
    public PaymentDto(String paymentId, String orderId, double paidAmount, LocalDate paymentDate, String method, String type) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.paidAmount = paidAmount;
        this.paymentDate = paymentDate;
        this.method = method;
        this.type = type;
    }

    // Getters
    public String getPaymentId() {
        return paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getMethod() {
        return method;
    }

    public String getType() {
        return type;
    }

    // Setters
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setType(String type) {
        this.type = type;
    }
}
