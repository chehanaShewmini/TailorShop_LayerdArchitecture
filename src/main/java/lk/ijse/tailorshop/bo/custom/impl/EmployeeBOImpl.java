package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.EmployeeBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.EmployeeDAO;
import lk.ijse.tailorshop.dto.EmployeeDto;
import lk.ijse.tailorshop.entity.Employee;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeBOImpl implements EmployeeBO {

    EmployeeDAO employeeDAO = (EmployeeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.EMPLOYEE);

    @Override
    public boolean saveEmployee(EmployeeDto dto) throws SQLException, ClassNotFoundException {
        return employeeDAO.save(new Employee(
                dto.getEmployeeId(),
                dto.getName(),
                dto.getRole(),
                dto.getContact(),
                dto.getAddress()
        ));
    }

    @Override
    public boolean updateEmployee(EmployeeDto dto) throws SQLException, ClassNotFoundException {
        return employeeDAO.update(new Employee(
                dto.getEmployeeId(),
                dto.getName(),
                dto.getRole(),
                dto.getContact(),
                dto.getAddress()
        ));
    }

    @Override
    public boolean deleteEmployee(String id) throws SQLException, ClassNotFoundException {
        return employeeDAO.delete(id);
    }

    @Override
    public EmployeeDto searchEmployee(String id) throws SQLException, ClassNotFoundException {
        Employee e = employeeDAO.search(id);
        if (e != null) {
            return new EmployeeDto(
                    e.getEmployeeId(),
                    e.getName(),
                    e.getRole(),
                    e.getContact(),
                    e.getAddress()
            );
        }
        return null;
    }

    @Override
    public ArrayList<EmployeeDto> getAllEmployees() throws SQLException, ClassNotFoundException {
        ArrayList<Employee> all = employeeDAO.getAll();
        ArrayList<EmployeeDto> dtoList = new ArrayList<>();
        for (Employee e : all) {
            dtoList.add(new EmployeeDto(
                    e.getEmployeeId(),
                    e.getName(),
                    e.getRole(),
                    e.getContact(),
                    e.getAddress()
            ));
        }
        return dtoList;
    }

    @Override
    public String generateNewEmployeeId() throws SQLException, ClassNotFoundException {
        return employeeDAO.generateNewId();
    }

    @Override
    public boolean existEmployee(String id) throws SQLException, ClassNotFoundException {
        return employeeDAO.exist(id);
    }

    @Override
    public List<String> getEmployeeIdsByRole(String role) throws SQLException, ClassNotFoundException {
        return employeeDAO.getEmployeeIdsByRole(role);
    }

    @Override
    public List<String> getAllEmployeeIds() throws SQLException, ClassNotFoundException {
        return employeeDAO.getAllEmployeeIds();
    }
}
