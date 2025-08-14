package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.SupplierDto;
import lk.ijse.tailorshop.entity.Supplier;

import java.sql.SQLException;
import java.util.List;

public interface SupplierDAO extends CrudDAO<Supplier> {

    // Additional method to get all supplier IDs (based on your DAOImpl)
    List<String> getAllSupplierIds() throws SQLException, ClassNotFoundException;

    List<String> getIds();
}
