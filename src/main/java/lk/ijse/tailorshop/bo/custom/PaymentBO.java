package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.dto.PaymentDto;

import java.sql.SQLException;
import java.util.List;

public interface PaymentBO extends SuperBO {

    boolean savePayment(PaymentDto dto) throws SQLException, ClassNotFoundException;

    boolean updatePayment(PaymentDto dto) throws SQLException, ClassNotFoundException;

    boolean deletePayment(String paymentId) throws SQLException, ClassNotFoundException;

    List<PaymentDto> getAllPayments() throws SQLException, ClassNotFoundException;

    String generateNewPaymentId() throws SQLException, ClassNotFoundException;

    PaymentDto searchPayment(String paymentId) throws SQLException, ClassNotFoundException;

    boolean paymentExists(String paymentId) throws SQLException, ClassNotFoundException;

    List<String> getAllOrderIds() throws SQLException, ClassNotFoundException;
}
