package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.TaskDAO;
import lk.ijse.tailorshop.entity.Task;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TaskDAOImpl implements TaskDAO {

    @Override
    public boolean save(Task entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Task (Task_ID, Order_ID, Clothing_Item, Employee_ID, Status, Notes) VALUES (?, ?, ?, ?, ?, ?)",
                entity.getTaskId(),
                entity.getOrderId(),
                entity.getClothingItem(),
                entity.getEmployeeId(),
                entity.getStatus(),
                entity.getNotes()
        );
    }

    @Override
    public boolean update(Task entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Task SET Order_ID = ?, Clothing_Item = ?, Employee_ID = ?, Status = ?, Notes = ? WHERE Task_ID = ?",
                entity.getOrderId(),
                entity.getClothingItem(),
                entity.getEmployeeId(),
                entity.getStatus(),
                entity.getNotes(),
                entity.getTaskId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM Task WHERE Task_ID = ?", id);
    }

    @Override
    public ArrayList<Task> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Task");
        ArrayList<Task> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Task(
                    rst.getString("Task_ID"),
                    rst.getString("Order_ID"),
                    rst.getString("Clothing_Item"),
                    rst.getString("Employee_ID"),
                    rst.getString("Status"),
                    rst.getString("Notes")
            ));
        }
        return list;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Task_ID FROM Task WHERE Task_ID = ?", id);
        return rst.next();
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Task_ID FROM Task ORDER BY Task_ID DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int nextNum = Integer.parseInt(lastId.replace("T", "")) + 1;
            return String.format("T%03d", nextNum);
        }
        return "T001";
    }

    @Override
    public Task search(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Task WHERE Task_ID = ?", id);
        if (rst.next()) {
            return new Task(
                    rst.getString("Task_ID"),
                    rst.getString("Order_ID"),
                    rst.getString("Clothing_Item"),
                    rst.getString("Employee_ID"),
                    rst.getString("Status"),
                    rst.getString("Notes")
            );
        }
        return null;
    }
}
