package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.PaymentDto;
import lk.ijse.tailorshop.entity.Payment;

import java.sql.SQLException;
import java.util.List;

public interface PaymentDAO extends CrudDAO<Payment> {

    // If you want, add specific methods here, for example:
    List<String> getAllOrderIds() throws SQLException, ClassNotFoundException;

}
