package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.MeasurementsDAO;
import lk.ijse.tailorshop.dto.MeasurementsDto;
import lk.ijse.tailorshop.entity.Measurements;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MeasurementsDAOImpl implements MeasurementsDAO {

    @Override
    public boolean save(Measurements entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "INSERT INTO Measurement VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                entity.getMeasurementId(),
                entity.getCustomerId(),
                entity.getChest(),
                entity.getWaist(),
                entity.getHip(),
                entity.getShoulder(),
                entity.getSleeveLength(),
                entity.getLength(),
                entity.getNeck(),
                entity.getNotes()
        );
    }

    @Override
    public boolean update(Measurements entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate(
                "UPDATE Measurement SET Customer_ID=?, Chest=?, Waist=?, Hip=?, Shoulder=?, Sleeve_Length=?, Length=?, Neck=?, Notes=? WHERE Measurement_ID=?",
                entity.getCustomerId(),
                entity.getChest(),
                entity.getWaist(),
                entity.getHip(),
                entity.getShoulder(),
                entity.getSleeveLength(),
                entity.getLength(),
                entity.getNeck(),
                entity.getNotes(),
                entity.getMeasurementId() // Moved to last to match WHERE
        );
    }

    @Override
    public boolean delete(String measurementId) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM Measurement WHERE Measurement_ID=?", measurementId);
    }

    @Override
    public ArrayList<Measurements> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Measurement");
        ArrayList<Measurements> measurementsList = new ArrayList<>();

        while (rst.next()) { // Fixed: loop through all results
            Measurements entity = new Measurements(
                    rst.getString("Measurement_ID"),
                    rst.getString("Customer_ID"),
                    rst.getDouble("Chest"),
                    rst.getDouble("Waist"),
                    rst.getDouble("Hip"),
                    rst.getDouble("Shoulder"),
                    rst.getDouble("Sleeve_Length"),
                    rst.getDouble("Length"),
                    rst.getDouble("Neck"),
                    rst.getString("Notes")
            );
            measurementsList.add(entity);
        }
        return measurementsList;
    }

    @Override
    public Measurements search(String measurementId) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Measurement WHERE Measurement_ID=?", measurementId);
        if (rst.next()) {
            return new Measurements(
                    rst.getString("Measurement_ID"),
                    rst.getString("Customer_ID"),
                    rst.getDouble("Chest"),
                    rst.getDouble("Waist"),
                    rst.getDouble("Hip"),
                    rst.getDouble("Shoulder"),
                    rst.getDouble("Sleeve_Length"),
                    rst.getDouble("Length"),
                    rst.getDouble("Neck"),
                    rst.getString("Notes")
            );
        }
        return null;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Measurement_ID FROM Measurement WHERE Measurement_ID=?", id);
        return rst.next();
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT Measurement_ID FROM Measurement ORDER BY Measurement_ID DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int num = Integer.parseInt(lastId.substring(1));
            num++;
            return String.format("M%03d", num);
        }
        return "M001";
    }

    @Override
    public MeasurementsDto getMeasurementByCustomerId(String customerId) throws SQLException, ClassNotFoundException {
        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Measurement WHERE Customer_ID = ?", customerId);
        if (rst.next()) {
            return new MeasurementsDto(
                    rst.getString("Measurement_ID"),
                    rst.getString("Customer_ID"),
                    rst.getDouble("Chest"),
                    rst.getDouble("Waist"),
                    rst.getDouble("Hip"),
                    rst.getDouble("Shoulder"),
                    rst.getDouble("Sleeve_Length"),
                    rst.getDouble("Length"),
                    rst.getDouble("Neck"),
                    rst.getString("Notes")
            );
        }
        return null;
    }
}
