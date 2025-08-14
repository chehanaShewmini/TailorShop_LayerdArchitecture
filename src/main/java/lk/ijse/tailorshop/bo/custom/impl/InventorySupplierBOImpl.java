package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.InventorySupplierBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.InventoryDAO;
import lk.ijse.tailorshop.dao.custom.InventorySupplierDAO;
import lk.ijse.tailorshop.dao.custom.SupplierDAO;
import lk.ijse.tailorshop.dto.InventorySupplierDto;
import lk.ijse.tailorshop.entity.InventorySupplier;
import lk.ijse.tailorshop.entity.Supplier;

import java.sql.Array;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventorySupplierBOImpl implements InventorySupplierBO {

      InventorySupplierDAO inventorySupplierDAO =
            (InventorySupplierDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY_SUPPLIER);
      InventoryDAO inventoryDAO=
              (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);
        SupplierDAO supplierDAO=
                (SupplierDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SUPPLIER);

    @Override
    public List<String> getItemIds() throws SQLException, ClassNotFoundException {
        return InventoryDAO.getIds();
    }

    @Override
    public List<String> getSupplierIds() throws SQLException, ClassNotFoundException {
        return supplierDAO.getIds();
    }

    @Override
    public List<InventorySupplierDto> getAllInventorySuppliers() throws SQLException, ClassNotFoundException {
        ArrayList<InventorySupplier> entities = inventorySupplierDAO.getAll();
        ArrayList<InventorySupplierDto> dtos = new ArrayList<>();
        for (InventorySupplier e : entities) {
            dtos.add(new InventorySupplierDto(
                    e.getTransactionId(),
                    e.getItemId(),
                    e.getSupplierId(),
                    e.getQuantity(),
                    e.getDate()
            ));
        }
        return dtos;
    }

    @Override
    public boolean saveInventorySupplier(InventorySupplierDto dto) throws SQLException, ClassNotFoundException {
        return inventorySupplierDAO.save(new InventorySupplier(
                dto.getTransactionId(),
                dto.getItemId(),
                dto.getSupplierId(),
                dto.getQuantity(),
                dto.getDate()
        ));
    }

    @Override
    public boolean updateInventorySupplier(InventorySupplierDto dto) throws SQLException, ClassNotFoundException {
        return inventorySupplierDAO.update(new InventorySupplier(
                dto.getTransactionId(),
                dto.getItemId(),
                dto.getSupplierId(),
                dto.getQuantity(),
                dto.getDate()
        ));
    }

    @Override
    public boolean deleteInventorySupplier(String transactionId) throws SQLException, ClassNotFoundException {
        return inventorySupplierDAO.delete(transactionId);
    }

    @Override
    public InventorySupplierDto searchInventorySupplier(String transactionId) throws SQLException, ClassNotFoundException {
        InventorySupplier e = inventorySupplierDAO.search(transactionId);
        if (e != null) {
            return new InventorySupplierDto(
                    e.getTransactionId(),
                    e.getItemId(),
                    e.getSupplierId(),
                    e.getQuantity(),
                    e.getDate()
            );
        }
        return null;
    }

    @Override
    public String generateNewTransactionId() throws SQLException, ClassNotFoundException {
        return inventorySupplierDAO.generateNewId();
    }

    @Override
    public boolean existsTransaction(String transactionId) throws SQLException, ClassNotFoundException {
        return inventorySupplierDAO.exist(transactionId);
    }

}
