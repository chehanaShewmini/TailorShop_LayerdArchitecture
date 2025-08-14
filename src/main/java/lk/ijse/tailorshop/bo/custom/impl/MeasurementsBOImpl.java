package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.MeasurementsBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.MeasurementsDAO;
import lk.ijse.tailorshop.dto.MeasurementsDto;
import lk.ijse.tailorshop.entity.Measurements;

import java.sql.SQLException;
import java.util.ArrayList;

public class MeasurementsBOImpl implements MeasurementsBO {

      MeasurementsDAO measurementsDAO =
            (MeasurementsDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.MEASUREMENTS);

    @Override
    public boolean saveMeasurement(MeasurementsDto dto) throws SQLException, ClassNotFoundException {
        return measurementsDAO.save(
                new Measurements(
                        dto.getMeasurementId(),
                dto.getCustomerId(),
                dto.getChest(),
               dto.getWaist(),
                dto.getHip(),
                dto.getShoulder(),
                dto.getSleeveLength(),
                dto.getLength(),
                dto.getNeck(),
                dto.getNotes()
                )
        );
    }

    @Override
    public boolean updateMeasurement(MeasurementsDto dto) throws SQLException, ClassNotFoundException {
        return measurementsDAO.update(new Measurements(
                dto.getMeasurementId(),
                dto.getCustomerId(),
                dto.getChest(),
                dto.getWaist(),
                dto.getHip(),
                dto.getShoulder(),
                dto.getSleeveLength(),
                dto.getLength(),
                dto.getNeck(),
                dto.getNotes()
        ));
    }

    @Override
    public boolean deleteMeasurement(String measurementId) throws SQLException, ClassNotFoundException {
        return measurementsDAO.delete(measurementId);
    }

    @Override
    public ArrayList<MeasurementsDto> getAllMeasurements() throws SQLException, ClassNotFoundException {
        ArrayList<Measurements> all = measurementsDAO.getAll();
        ArrayList<MeasurementsDto> dtos = new ArrayList<>();
        for (Measurements m : all) {
            dtos.add(new MeasurementsDto(
                    m.getMeasurementId(),
                    m.getCustomerId(),
                    m.getChest(),
                    m.getWaist(),
                    m.getHip(),
                    m.getShoulder(),
                    m.getSleeveLength(),
                    m.getLength(),
                    m.getNeck(),
                    m.getNotes()
            ));
        }
        return dtos;
    }

    @Override
    public MeasurementsDto searchMeasurement(String measurementId) throws SQLException, ClassNotFoundException {
        Measurements m = measurementsDAO.search(measurementId);
        if (m != null) {
            return new MeasurementsDto(
                    m.getMeasurementId(),
                    m.getCustomerId(),
                    m.getChest(),
                    m.getWaist(),
                    m.getHip(),
                    m.getShoulder(),
                    m.getSleeveLength(),
                    m.getLength(),
                    m.getNeck(),
                    m.getNotes()
            );
        }
        return null;
    }

    @Override
    public boolean existMeasurement(String id) throws SQLException, ClassNotFoundException {
        return measurementsDAO.exist(id);
    }

    @Override
    public String generateNewMeasurementId() throws SQLException, ClassNotFoundException {
        return measurementsDAO.generateNewId();
    }

    @Override
    public MeasurementsDto getMeasurementByCustomerId(String customerId) throws SQLException, ClassNotFoundException {
        return measurementsDAO.getMeasurementByCustomerId(customerId); // DAO already returns DTO
    }
}
