package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.CustomerDto;
import lk.ijse.tailorshop.entity.Customer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface CustomerDAO extends CrudDAO<Customer> {

    List<String> getAllCustomerIds() throws SQLException, ClassNotFoundException;

}
