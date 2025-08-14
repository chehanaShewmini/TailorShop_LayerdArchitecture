package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.InventoryBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.InventoryDAO;
import lk.ijse.tailorshop.dto.InventoryDto;
import lk.ijse.tailorshop.entity.Inventory;

import java.sql.SQLException;
import java.util.ArrayList;

public class InventoryBOImpl implements InventoryBO {

      InventoryDAO inventoryDAO = (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);

    @Override
    public ArrayList<InventoryDto> getAllInventory() throws SQLException, ClassNotFoundException {
        ArrayList<Inventory> entity = inventoryDAO.getAll();
        ArrayList<InventoryDto> inventoryDtos = new ArrayList<>();
        for (Inventory e : entity) {
            inventoryDtos.add(new InventoryDto(
                    e.getItemId(),
                    e.getName(),
                    e.getDescription(),
                    e.getQuantity(),
                    e.getUnitPrice()
            ));
        }
        return inventoryDtos;
    }

    @Override
    public boolean saveInventory(InventoryDto dto) throws SQLException, ClassNotFoundException {
        return inventoryDAO.save(new Inventory(
                dto.getItemId(),
                dto.getName(),
                dto.getDescription(),
                dto.getQuantity(),
                dto.getUnitPrice()
        ));
    }

    @Override
    public boolean updateInventory(InventoryDto dto) throws SQLException, ClassNotFoundException {
        return inventoryDAO.update(new Inventory(
                dto.getItemId(),
                dto.getName(),
                dto.getDescription(),
                dto.getQuantity(),
                dto.getUnitPrice()
        ));
    }

    @Override
    public boolean deleteInventory(String id) throws SQLException, ClassNotFoundException {
        return inventoryDAO.delete(id);
    }

    @Override
    public boolean existInventory(String id) throws SQLException, ClassNotFoundException {
        return inventoryDAO.exist(id);
    }

    @Override
    public String generateNewInventoryId() throws SQLException, ClassNotFoundException {
        return inventoryDAO.generateNewId();
    }

    @Override
    public InventoryDto searchInventory(String id) throws SQLException, ClassNotFoundException {
        Inventory e = inventoryDAO.search(id);
        if (e != null) {
            return new InventoryDto(
                    e.getItemId(),
                    e.getName(),
                    e.getDescription(),
                    e.getQuantity(),
                    e.getUnitPrice()
            );
        }
        return null;
    }
}
