package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.InventorySupplierDto;
import lk.ijse.tailorshop.entity.InventorySupplier;

import java.sql.SQLException;

public interface InventorySupplierDAO extends CrudDAO<InventorySupplier> {

    // Note:
    // - save() should handle your saveTransaction logic including transaction management
    // - update(), delete(), getAll(), search(), generateNewId(), exist() are inherited from CrudDAO
    // - You can add any InventorySupplier specific methods here if needed

}
