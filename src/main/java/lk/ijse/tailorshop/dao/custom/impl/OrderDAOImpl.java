package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.OrderDAO;
import lk.ijse.tailorshop.entity.Order;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public boolean save(Order entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Orders VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                entity.getOrderId(),
                entity.getCustomerId(),
                java.sql.Date.valueOf(entity.getOrderDate()),
                java.sql.Date.valueOf(entity.getDueDate()),
                entity.getOrderType(),
                entity.getEmployeeId(),
                entity.getTotalAmount(),
                entity.getStatus()
        );
    }

    @Override
    public boolean update(Order entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Orders SET Customer_ID = ?, Order_Date = ?, Due_Date = ?, Order_Type = ?, Employee_ID = ?, Total_Amount = ?, Status = ? WHERE Order_ID = ?",
                entity.getCustomerId(),
                java.sql.Date.valueOf(entity.getOrderDate()),
                java.sql.Date.valueOf(entity.getDueDate()),
                entity.getOrderType(),
                entity.getEmployeeId(),
                entity.getTotalAmount(),
                entity.getStatus(),
                entity.getOrderId()
        );
    }

    @Override
    public boolean delete(String orderId) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM Orders WHERE Order_ID = ?", orderId);
    }

    @Override
    public ArrayList<Order> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Orders");
        ArrayList<Order> orderList = new ArrayList<>();

        while (rst.next()) {
            orderList.add(new Order(
                    rst.getString("Order_ID"),
                    rst.getString("Customer_ID"),
                    rst.getDate("Order_Date").toLocalDate(),
                    rst.getDate("Due_Date").toLocalDate(),
                    rst.getString("Order_Type"),
                    rst.getString("Employee_ID"),
                    rst.getDouble("Total_Amount"),
                    rst.getString("Status")
            ));
        }
        return orderList;
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Order_ID FROM Orders ORDER BY Order_ID DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int num = Integer.parseInt(lastId.replace("O", "")) + 1;
            return String.format("O%03d", num);
        } else {
            return "O001";
        }
    }

    @Override
    public Order search(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Orders WHERE Order_ID = ?", id);
        if (rst.next()) {
            return new Order(
                    rst.getString("Order_ID"),
                    rst.getString("Customer_ID"),
                    rst.getDate("Order_Date").toLocalDate(),
                    rst.getDate("Due_Date").toLocalDate(),
                    rst.getString("Order_Type"),
                    rst.getString("Employee_ID"),
                    rst.getDouble("Total_Amount"),
                    rst.getString("Status")
            );
        }
        return null;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Order_ID FROM Orders WHERE Order_ID = ?", id);
        return rst.next();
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
