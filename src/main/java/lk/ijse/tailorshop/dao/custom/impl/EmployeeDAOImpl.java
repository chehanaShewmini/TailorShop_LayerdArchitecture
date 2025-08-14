package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.EmployeeDAO;
import lk.ijse.tailorshop.entity.Employee;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public boolean save(Employee entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Employee (Employee_ID, Name, Role, Contact, Address) VALUES (?, ?, ?, ?, ?)",
                entity.getEmployeeId(),
                entity.getName(),
                entity.getRole(),
                entity.getContact(),
                entity.getAddress()
        );
    }

    @Override
    public boolean update(Employee entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Employee SET Name=?, Role=?, Contact=?, Address=? WHERE Employee_ID=?",
                entity.getName(),
                entity.getRole(),
                entity.getContact(),
                entity.getAddress(),
                entity.getEmployeeId()
        );
    }

    @Override
    public boolean delete(String employeeId) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM Employee WHERE Employee_ID=?", employeeId);
    }

    @Override
    public ArrayList<Employee> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Employee");
        ArrayList<Employee> employees = new ArrayList<>();
        while (rst.next()) {
            Employee entity = new Employee(
                    rst.getString("Employee_ID"),
                    rst.getString("Name"),
                    rst.getString("Role"),
                    rst.getString("Contact"),
                    rst.getString("Address")
            );
            employees.add(entity);
        }
        return employees;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Employee_ID FROM Employee WHERE Employee_ID=?", id);
        return rst.next();
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Employee_ID FROM Employee ORDER BY Employee_ID DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1); // e.g., "E005"
            int num = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("E%03d", num); // e.g., E006
        } else {
            return "E001";
        }
    }

    @Override
    public Employee search(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Employee WHERE Employee_ID=?", id);
        if (rst.next()) {
            return new Employee(
                    rst.getString("Employee_ID"),
                    rst.getString("Name"),
                    rst.getString("Role"),
                    rst.getString("Contact"),
                    rst.getString("Address")
            );
        }
        return null;
    }

    public List<String> getEmployeeIdsByRole(String role) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Employee_ID FROM Employee WHERE Role = ?", role);
        List<String> ids = new ArrayList<>();
        while (rst.next()) {
            ids.add(rst.getString("Employee_ID"));
        }
        return ids;
    }

    public List<String> getAllEmployeeIds() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Employee_ID FROM Employee");
        List<String> employeeIds = new ArrayList<>();
        while (rst.next()) {
            employeeIds.add(rst.getString("Employee_ID"));
        }
        return employeeIds;
    }
}
