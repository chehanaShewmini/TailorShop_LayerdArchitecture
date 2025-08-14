package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.bo.custom.SuperBO;
import lk.ijse.tailorshop.dto.InventoryDto;

import java.sql.SQLException;
import java.util.ArrayList;

public interface InventoryBO extends SuperBO {

    ArrayList<InventoryDto> getAllInventory() throws SQLException, ClassNotFoundException;
    boolean saveInventory(InventoryDto dto) throws SQLException, ClassNotFoundException;
    boolean updateInventory(InventoryDto dto) throws SQLException, ClassNotFoundException;
    boolean deleteInventory(String id) throws SQLException, ClassNotFoundException;
    boolean existInventory(String id) throws SQLException, ClassNotFoundException;
    String generateNewInventoryId() throws SQLException, ClassNotFoundException;
    InventoryDto searchInventory(String id) throws SQLException, ClassNotFoundException;
}
