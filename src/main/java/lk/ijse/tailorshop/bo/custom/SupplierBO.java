package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.dto.SupplierDto;

import java.sql.SQLException;
import java.util.List;

public interface SupplierBO  extends SuperBO{

    boolean addSupplier(SupplierDto dto) throws SQLException, ClassNotFoundException;

    boolean updateSupplier(SupplierDto dto) throws SQLException, ClassNotFoundException;

    boolean deleteSupplier(String supplierId) throws SQLException, ClassNotFoundException;

    SupplierDto searchSupplier(String supplierId) throws SQLException, ClassNotFoundException;

    List<SupplierDto> getAllSuppliers() throws SQLException, ClassNotFoundException;

    String generateNewSupplierId() throws SQLException, ClassNotFoundException;

    List<String> getAllSupplierIds() throws SQLException, ClassNotFoundException;
}
