package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.PaymentBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.PaymentDAO;
import lk.ijse.tailorshop.dto.PaymentDto;
import lk.ijse.tailorshop.entity.Payment;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentBOImpl implements PaymentBO {

    private final PaymentDAO paymentDAO =
            (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);

    @Override
    public boolean savePayment(PaymentDto dto) throws SQLException, ClassNotFoundException {
        return paymentDAO.save(new Payment(
                dto.getPaymentId(),
                dto.getOrderId(),
                dto.getPaidAmount(),
                dto.getPaymentDate(),
                dto.getMethod(),
                dto.getType()
        ));
    }

    @Override
    public boolean updatePayment(PaymentDto dto) throws SQLException, ClassNotFoundException {
        return paymentDAO.update(new Payment(
                dto.getPaymentId(),
                dto.getOrderId(),
                dto.getPaidAmount(),
                dto.getPaymentDate(),
                dto.getMethod(),
                dto.getType()
        ));
    }

    @Override
    public boolean deletePayment(String paymentId) throws SQLException, ClassNotFoundException {
        return paymentDAO.delete(paymentId);
    }

    @Override
    public List<PaymentDto> getAllPayments() throws SQLException, ClassNotFoundException {
        List<Payment> allPayments = paymentDAO.getAll();
        List<PaymentDto> dtos = new ArrayList<>();
        for (Payment p : allPayments) {
            dtos.add(new PaymentDto(
                    p.getPaymentId(),
                    p.getOrderId(),
                    p.getPaidAmount(),
                    p.getPaymentDate(),
                    p.getMethod(),
                    p.getType()
            ));
        }
        return dtos;
    }

    @Override
    public String generateNewPaymentId() throws SQLException, ClassNotFoundException {
        return paymentDAO.generateNewId();
    }

    @Override
    public PaymentDto searchPayment(String paymentId) throws SQLException, ClassNotFoundException {
        Payment p = paymentDAO.search(paymentId);
        if (p != null) {
            return new PaymentDto(
                    p.getPaymentId(),
                    p.getOrderId(),
                    p.getPaidAmount(),
                    p.getPaymentDate(),
                    p.getMethod(),
                    p.getType()
            );
        }
        return null;
    }

    @Override
    public boolean paymentExists(String paymentId) throws SQLException, ClassNotFoundException {
        return paymentDAO.exist(paymentId);
    }

    @Override
    public List<String> getAllOrderIds() throws SQLException, ClassNotFoundException {
        return paymentDAO.getAllOrderIds();
    }
}
