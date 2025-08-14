package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.dto.OrderDto;

import java.sql.SQLException;
import java.util.List;

public interface OrderBO extends SuperBO{
    boolean saveOrder(OrderDto dto) throws SQLException, ClassNotFoundException;
    boolean updateOrder(OrderDto dto) throws SQLException, ClassNotFoundException;
    boolean deleteOrder(String orderId) throws SQLException, ClassNotFoundException;
    List<OrderDto> getAllOrders() throws SQLException, ClassNotFoundException;
    String generateNewOrderId() throws SQLException, ClassNotFoundException;
    OrderDto searchOrder(String orderId) throws SQLException, ClassNotFoundException;
    boolean orderExists(String orderId) throws SQLException, ClassNotFoundException;
    List<String> getAllOrderIds() throws SQLException, ClassNotFoundException;
}
