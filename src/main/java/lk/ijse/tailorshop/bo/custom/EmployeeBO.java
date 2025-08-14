package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.bo.custom.SuperBO;
import lk.ijse.tailorshop.dto.EmployeeDto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface EmployeeBO extends SuperBO {
    boolean saveEmployee(EmployeeDto dto) throws SQLException, ClassNotFoundException;
    boolean updateEmployee(EmployeeDto dto) throws SQLException, ClassNotFoundException;
    boolean deleteEmployee(String id) throws SQLException, ClassNotFoundException;
    EmployeeDto searchEmployee(String id) throws SQLException, ClassNotFoundException;
    ArrayList<EmployeeDto> getAllEmployees() throws SQLException, ClassNotFoundException;
    String generateNewEmployeeId() throws SQLException, ClassNotFoundException;
    boolean existEmployee(String id) throws SQLException, ClassNotFoundException;
    List<String> getEmployeeIdsByRole(String role) throws SQLException, ClassNotFoundException;
    List<String> getAllEmployeeIds() throws SQLException, ClassNotFoundException;


}
