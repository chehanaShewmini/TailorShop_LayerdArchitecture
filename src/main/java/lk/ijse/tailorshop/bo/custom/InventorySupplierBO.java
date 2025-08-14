package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.bo.custom.SuperBO;
import lk.ijse.tailorshop.dto.InventorySupplierDto;

import java.sql.SQLException;
import java.util.List;

public interface InventorySupplierBO extends SuperBO {
    List<InventorySupplierDto> getAllInventorySuppliers() throws SQLException, ClassNotFoundException;
    boolean saveInventorySupplier(InventorySupplierDto dto) throws SQLException, ClassNotFoundException;
    boolean updateInventorySupplier(InventorySupplierDto dto) throws SQLException, ClassNotFoundException;
    boolean deleteInventorySupplier(String transactionId) throws SQLException, ClassNotFoundException;
    InventorySupplierDto searchInventorySupplier(String transactionId) throws SQLException, ClassNotFoundException;
    String generateNewTransactionId() throws SQLException, ClassNotFoundException;

    boolean existsTransaction(String transactionId) throws SQLException, ClassNotFoundException;


    List<String> getItemIds() throws SQLException, ClassNotFoundException;
    List<String> getSupplierIds() throws SQLException, ClassNotFoundException;
}
