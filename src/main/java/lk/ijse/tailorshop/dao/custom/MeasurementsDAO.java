package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.MeasurementsDto;
import lk.ijse.tailorshop.entity.Measurements;

import java.sql.SQLException;

public interface MeasurementsDAO extends CrudDAO<Measurements> {

    // Optional: You can add any specific method for Measurements here, for example:
    MeasurementsDto getMeasurementByCustomerId(String customerId) throws SQLException, ClassNotFoundException;

}
