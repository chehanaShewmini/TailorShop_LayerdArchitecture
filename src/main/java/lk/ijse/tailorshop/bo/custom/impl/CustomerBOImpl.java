package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.CustomerBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.CustomerDAO;
import lk.ijse.tailorshop.dto.CustomerDto;
import lk.ijse.tailorshop.entity.Customer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerBOImpl implements CustomerBO {

    CustomerDAO customerDAO =
            (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);


    @Override
    public List<String> getAllCustomerIds() throws SQLException, ClassNotFoundException {
        return customerDAO.getAllCustomerIds();
    }


    @Override
    public ArrayList<CustomerDto> getAllCustomers() throws SQLException, ClassNotFoundException {
        ArrayList<Customer> entity = customerDAO.getAll();
        ArrayList<CustomerDto> customerDTO = new ArrayList<>();

        for (Customer c : entity) {
            customerDTO.add(new CustomerDto(
                    c.getCustomerId(),
                    c.getName(),
                    c.getContact(),
                    c.getAddress(),
                    c.getJoinDate()
            ));
        }
        return customerDTO;
    }

    @Override
    public boolean saveCustomer(CustomerDto dto) throws SQLException, ClassNotFoundException {
        return customerDAO.save(
                new Customer(
                        dto.getCustomerId(),
                        dto.getName(),
                        dto.getContact(),
                        dto.getAddress(),
                        dto.getJoinDate()
                ));
    }

    @Override
    public boolean updateCustomer(CustomerDto dto) throws SQLException, ClassNotFoundException {
        return customerDAO.update(
                new Customer(
                        dto.getCustomerId(),
                        dto.getName(),
                        dto.getContact(),
                        dto.getAddress(),
                        dto.getJoinDate()
                ));
    }

    @Override
    public boolean searchCustomer(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean existCustomer(String id) throws SQLException, ClassNotFoundException {
        return customerDAO.exist(id);
    }

    @Override
    public boolean deleteCustomer(String id) throws SQLException, ClassNotFoundException {
        return customerDAO.delete(id);
    }

    @Override
    public String generateNewCustomerId() throws SQLException, ClassNotFoundException {
        return customerDAO.generateNewId();
    }
}
