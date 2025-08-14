package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.dto.CustomerDto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface CustomerBO extends SuperBO{
    public ArrayList<CustomerDto> getAllCustomers() throws SQLException, ClassNotFoundException ;
    public boolean saveCustomer(CustomerDto customerDTO) throws SQLException,ClassNotFoundException ;
    public boolean updateCustomer(CustomerDto customerDTO) throws SQLException, ClassNotFoundException ;
    public boolean searchCustomer(String id) throws SQLException, ClassNotFoundException;
    public boolean deleteCustomer(String id) throws SQLException, ClassNotFoundException;
    public String generateNewCustomerId() throws SQLException, ClassNotFoundException;
    public boolean existCustomer(String id) throws SQLException, ClassNotFoundException ;
    List<String> getAllCustomerIds() throws SQLException, ClassNotFoundException;
}
