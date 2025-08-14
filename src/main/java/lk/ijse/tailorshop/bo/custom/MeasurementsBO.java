package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.dto.MeasurementsDto;

import java.sql.SQLException;
import java.util.ArrayList;

public interface MeasurementsBO extends SuperBO {
    boolean saveMeasurement(MeasurementsDto dto) throws SQLException, ClassNotFoundException;
    boolean updateMeasurement(MeasurementsDto dto) throws SQLException, ClassNotFoundException;
    boolean deleteMeasurement(String measurementId) throws SQLException, ClassNotFoundException;
    ArrayList<MeasurementsDto> getAllMeasurements() throws SQLException, ClassNotFoundException;
    MeasurementsDto searchMeasurement(String measurementId) throws SQLException, ClassNotFoundException;
    boolean existMeasurement(String id) throws SQLException, ClassNotFoundException;
    String generateNewMeasurementId() throws SQLException, ClassNotFoundException;
    MeasurementsDto getMeasurementByCustomerId(String customerId) throws SQLException, ClassNotFoundException;
}
