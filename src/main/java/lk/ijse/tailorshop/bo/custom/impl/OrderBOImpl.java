package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.OrderBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.OrderDAO;
import lk.ijse.tailorshop.dto.OrderDto;
import lk.ijse.tailorshop.entity.Order;

import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;

public class OrderBOImpl implements OrderBO {

      OrderDAO orderDAO = (OrderDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.ORDER);

    @Override
    public boolean saveOrder(OrderDto dto) throws SQLException, ClassNotFoundException {
        return orderDAO.save(new Order(
                dto.getOrderId(),
                dto.getCustomerId(),
                dto.getOrderDate(),
                dto.getDueDate(),
                dto.getOrderType(),
                dto.getEmployeeId(),
                dto.getTotalAmount(),
                dto.getStatus()
        ));
    }

    @Override
    public boolean updateOrder(OrderDto dto) throws SQLException, ClassNotFoundException {
        return orderDAO.update(new Order(
                dto.getOrderId(),
                dto.getCustomerId(),
                dto.getOrderDate(),
                dto.getDueDate(),
                dto.getOrderType(),
                dto.getEmployeeId(),
                dto.getTotalAmount(),
                dto.getStatus()
        ));
    }

    @Override
    public boolean deleteOrder(String orderId) throws SQLException, ClassNotFoundException {
        return orderDAO.delete(orderId);
    }

    @Override
    public List<OrderDto> getAllOrders() throws SQLException, ClassNotFoundException {
        List<Order> allOrders = orderDAO.getAll();
        List<OrderDto> dtos = new ArrayList<>();
        for (Order o : allOrders) {
            dtos.add(new OrderDto(
                    o.getOrderId(),
                    o.getCustomerId(),
                    o.getOrderDate(),
                    o.getDueDate(),
                    o.getOrderType(),
                    o.getEmployeeId(),
                    o.getTotalAmount(),
                    o.getStatus()
            ));
        }
        return dtos;
    }

    @Override
    public String generateNewOrderId() throws SQLException, ClassNotFoundException {
        return orderDAO.generateNewId();
    }

    @Override
    public OrderDto searchOrder(String orderId) throws SQLException, ClassNotFoundException {
        Order o = orderDAO.search(orderId);
        if (o != null) {
            return new OrderDto(
                    o.getOrderId(),
                    o.getCustomerId(),
                    o.getOrderDate(),
                    o.getDueDate(),
                    o.getOrderType(),
                    o.getEmployeeId(),
                    o.getTotalAmount(),
                    o.getStatus()
            );
        }
        return null;
    }

    @Override
    public boolean orderExists(String orderId) throws SQLException, ClassNotFoundException {
        return orderDAO.exist(orderId);
    }

    @Override
    public List<String> getAllOrderIds() throws SQLException, ClassNotFoundException {
        return orderDAO.getAllOrderIds();
    }
}
