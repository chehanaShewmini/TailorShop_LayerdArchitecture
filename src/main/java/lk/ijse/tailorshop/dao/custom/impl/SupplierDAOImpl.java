package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.SupplierDAO;
import lk.ijse.tailorshop.entity.Supplier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAOImpl implements SupplierDAO {

    @Override
    public boolean save(Supplier entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Supplier (Supplier_ID, Name, Contact, Email, Address) VALUES (?, ?, ?, ?, ?)",
                entity.getSupplierId(),
                entity.getName(),
                entity.getContact(),
                entity.getEmail(),
                entity.getAddress()
        );
    }

    @Override
    public boolean update(Supplier entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Supplier SET Name = ?, Contact = ?, Email = ?, Address = ? WHERE Supplier_ID = ?",
                entity.getName(),
                entity.getContact(),
                entity.getEmail(),
                entity.getAddress(),
                entity.getSupplierId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "DELETE FROM Supplier WHERE Supplier_ID = ?",
                id
        );
    }

    @Override
    public ArrayList<Supplier> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Supplier");
        ArrayList<Supplier> supplierList = new ArrayList<>();

        while (rst.next()) {
            supplierList.add(new Supplier(
                    rst.getString("Supplier_ID"),
                    rst.getString("Name"),
                    rst.getString("Contact"),
                    rst.getString("Email"),
                    rst.getString("Address")
            ));
        }
        return supplierList;
    }

    @Override
    public Supplier search(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Supplier WHERE Supplier_ID = ?", id);
        if (rst.next()) {
            return new Supplier(
                    rst.getString("Supplier_ID"),
                    rst.getString("Name"),
                    rst.getString("Contact"),
                    rst.getString("Email"),
                    rst.getString("Address")
            );
        }
        return null;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Supplier_ID FROM Supplier WHERE Supplier_ID = ?", id);
        return rst.next();
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery(
                "SELECT Supplier_ID FROM Supplier ORDER BY CAST(SUBSTRING(Supplier_ID, 2) AS UNSIGNED) DESC LIMIT 1"
        );
        if (rst.next()) {
            String lastId = rst.getString(1);
            int nextNum = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("S%03d", nextNum);
        } else {
            return "S001";
        }
    }

    @Override
    public List<String> getAllSupplierIds() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Supplier_ID FROM Supplier");
        List<String> ids = new ArrayList<>();
        while (rst.next()) {
            ids.add(rst.getString(1));
        }
        return ids;
    }

    @Override
    public List<String> getIds() {
        // Optional method if needed, can return getAllSupplierIds()
        try {
            return getAllSupplierIds();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
