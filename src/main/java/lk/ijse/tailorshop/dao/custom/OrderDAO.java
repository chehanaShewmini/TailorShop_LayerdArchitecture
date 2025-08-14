package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.OrderDto;
import lk.ijse.tailorshop.entity.Order;

import java.sql.SQLException;
import java.util.List;

public interface OrderDAO extends CrudDAO<Order> {

    // Optional: extra methods specific to Order, if needed
    List<String> getAllOrderIds() throws SQLException, ClassNotFoundException;

}
