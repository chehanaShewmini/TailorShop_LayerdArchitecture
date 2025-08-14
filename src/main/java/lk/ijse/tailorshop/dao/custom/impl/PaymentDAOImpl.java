package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.PaymentDAO;
import lk.ijse.tailorshop.entity.Payment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public boolean save(Payment entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Payment (Payment_ID, Order_ID, Paid_Amount, Payment_Date, Method, Type) VALUES (?, ?, ?, ?, ?, ?)",
                entity.getPaymentId(),
                entity.getOrderId(),
                entity.getPaidAmount(),
                java.sql.Date.valueOf(entity.getPaymentDate()),
                entity.getMethod(),
                entity.getType()
        );
    }

    @Override
    public boolean update(Payment entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Payment SET Order_ID = ?, Paid_Amount = ?, Payment_Date = ?, Method = ?, Type = ? WHERE Payment_ID = ?",
                entity.getOrderId(),
                entity.getPaidAmount(),
                java.sql.Date.valueOf(entity.getPaymentDate()),
                entity.getMethod(),
                entity.getType(),
                entity.getPaymentId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM Payment WHERE Payment_ID = ?", id);
    }

    @Override
    public ArrayList<Payment> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Payment");
        ArrayList<Payment> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Payment(
                    rst.getString("Payment_ID"),
                    rst.getString("Order_ID"),
                    rst.getDouble("Paid_Amount"),
                    rst.getDate("Payment_Date").toLocalDate(),
                    rst.getString("Method"),
                    rst.getString("Type")
            ));
        }
        return list;
    }

    @Override
    public Payment search(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Payment WHERE Payment_ID = ?", id);
        if (rst.next()) {
            return new Payment(
                    rst.getString("Payment_ID"),
                    rst.getString("Order_ID"),
                    rst.getDouble("Paid_Amount"),
                    rst.getDate("Payment_Date").toLocalDate(),
                    rst.getString("Method"),
                    rst.getString("Type")
            );
        }
        return null;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Payment_ID FROM Payment WHERE Payment_ID = ?", id);
        return rst.next();
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Payment_ID FROM Payment ORDER BY Payment_ID DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int nextNum = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("P%03d", nextNum);
        } else {
            return "P001";
        }
    }

    @Override
    public List<String> getAllOrderIds() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Order_ID FROM Orders");
        List<String> ids = new ArrayList<>();
        while (rst.next()) {
            ids.add(rst.getString(1));
        }
        return ids;
    }
}
