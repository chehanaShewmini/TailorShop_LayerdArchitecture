package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.InventorySupplierDAO;
import lk.ijse.tailorshop.entity.InventorySupplier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InventorySupplierDAOImpl implements InventorySupplierDAO {

    @Override
    public ArrayList<InventorySupplier> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Inventory_Supplier");
        ArrayList<InventorySupplier> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new InventorySupplier(
                    rst.getString("Transaction_ID"),
                    rst.getString("Item_ID"),
                    rst.getString("Supplier_ID"),
                    rst.getInt("Quantity"),
                    rst.getDate("Date").toLocalDate()
            ));
        }
        return list;
    }

    @Override
    public boolean save(InventorySupplier entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Inventory_Supplier (Transaction_ID, Item_ID, Supplier_ID, Quantity, Date) VALUES (?, ?, ?, ?, ?)",
                entity.getTransactionId(),
                entity.getItemId(),
                entity.getSupplierId(),
                entity.getQuantity(),
                entity.getDate()
        );
    }

    @Override
    public boolean update(InventorySupplier entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Inventory_Supplier SET Item_ID=?, Supplier_ID=?, Quantity=?, Date=? WHERE Transaction_ID=?",
                entity.getItemId(),
                entity.getSupplierId(),
                entity.getQuantity(),
                entity.getDate(),
                entity.getTransactionId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM Inventory_Supplier WHERE Transaction_ID=?", id);
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Transaction_ID FROM Inventory_Supplier WHERE Transaction_ID=?", id);
        return rst.next();
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Transaction_ID FROM Inventory_Supplier ORDER BY Transaction_ID DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1); // e.g. T005
            int newIdNum = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("T%03d", newIdNum);
        } else {
            return "T001";
        }
    }

    @Override
    public InventorySupplier search(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Inventory_Supplier WHERE Transaction_ID=?", id);
        if (rst.next()) {
            return new InventorySupplier(
                    rst.getString("Transaction_ID"),
                    rst.getString("Item_ID"),
                    rst.getString("Supplier_ID"),
                    rst.getInt("Quantity"),
                    rst.getDate("Date").toLocalDate()
            );
        }
        return null;
    }

}
