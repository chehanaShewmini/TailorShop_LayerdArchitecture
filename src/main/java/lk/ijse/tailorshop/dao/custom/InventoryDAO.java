package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.InventoryDto;
import lk.ijse.tailorshop.entity.Inventory;

import java.sql.SQLException;
import java.util.List;

public interface InventoryDAO extends CrudDAO<Inventory> {
    static List<String> getIds() {
        return null;
    }
}
