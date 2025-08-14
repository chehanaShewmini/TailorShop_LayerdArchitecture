package lk.ijse.tailorshop.dao.custom.impl;

import javafx.scene.control.TextField;
import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.InventoryDAO;
import lk.ijse.tailorshop.entity.Inventory;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InventoryDAOImpl implements InventoryDAO {

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery(
                "SELECT Item_ID FROM Inventory_Item ORDER BY Item_ID DESC LIMIT 1"
        );
        if (rst.next()) {
            String lastId = rst.getString(1);
            int num = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("I%03d", num);
        } else {
            return "I001";
        }
    }

    @Override
    public boolean save(Inventory entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Inventory_Item (Item_ID, Name, Description, Quantity, Unit_Price) VALUES (?, ?, ?, ?, ?)",
                entity.getItemId(),
                entity.getName(),
                entity.getDescription(),
                entity.getQuantity(),
                entity.getUnitPrice()
        );
    }

    @Override
    public boolean update(Inventory entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Inventory_Item SET Name=?, Description=?, Quantity=?, Unit_Price=? WHERE Item_ID=?",
                entity.getName(),
                entity.getDescription(),
                entity.getQuantity(),
                entity.getUnitPrice(),
                entity.getItemId() // ID last
        );
    }

    @Override
    public boolean delete(String itemId) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "DELETE FROM Inventory_Item WHERE Item_ID=?",
                itemId
        );
    }

    @Override
    public ArrayList<Inventory> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Inventory_Item");
        ArrayList<Inventory> inventories = new ArrayList<>();
        while (rst.next()) {
            inventories.add(new Inventory(
                    rst.getString("Item_ID"),
                    rst.getString("Name"),
                    rst.getString("Description"),
                    rst.getInt("Quantity"),
                    rst.getDouble("Unit_Price")
            ));
        }
        return inventories;
    }

    @Override
    public Inventory search(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery(
                "SELECT * FROM Inventory_Item WHERE Item_ID=?",
                id
        );
        if (rst.next()) {
            return new Inventory(
                    rst.getString("Item_ID"),
                    rst.getString("Name"),
                    rst.getString("Description"),
                    rst.getInt("Quantity"),
                    rst.getDouble("Unit_Price")
            );
        }
        return null;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery(
                "SELECT Item_ID FROM Inventory_Item WHERE Item_ID=?",
                id
        );
        return rst.next();
    }


    public void clearFields(TextField... fields) {
        for (TextField field : fields) {
            field.clear();
        }
    }
}
