package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.EmployeeDto;
import lk.ijse.tailorshop.entity.Employee;

import java.sql.SQLException;
import java.util.List;

public interface EmployeeDAO extends CrudDAO<Employee> {

    List<String> getEmployeeIdsByRole(String role) throws SQLException, ClassNotFoundException;

    List<String> getAllEmployeeIds() throws SQLException, ClassNotFoundException;

}
