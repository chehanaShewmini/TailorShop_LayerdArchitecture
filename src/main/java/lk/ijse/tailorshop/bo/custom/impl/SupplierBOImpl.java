package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.SupplierBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.SupplierDAO;
import lk.ijse.tailorshop.dto.SupplierDto;
import lk.ijse.tailorshop.entity.Supplier;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierBOImpl implements SupplierBO {

    private final SupplierDAO supplierDAO = (SupplierDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SUPPLIER);

    @Override
    public boolean addSupplier(SupplierDto dto) throws SQLException, ClassNotFoundException {
        return supplierDAO.save(new Supplier(
                dto.getSupplierId(),
                dto.getName(),
                dto.getContact(),
                dto.getEmail(),
                dto.getAddress()
        ));
    }

    @Override
    public boolean updateSupplier(SupplierDto dto) throws SQLException, ClassNotFoundException {
        return supplierDAO.update(new Supplier(
                dto.getSupplierId(),
                dto.getName(),
                dto.getContact(),
                dto.getEmail(),
                dto.getAddress()
        ));
    }

    @Override
    public boolean deleteSupplier(String supplierId) throws SQLException, ClassNotFoundException {
        return supplierDAO.delete(supplierId);
    }

    @Override
    public SupplierDto searchSupplier(String supplierId) throws SQLException, ClassNotFoundException {
        Supplier supplier = supplierDAO.search(supplierId);
        if (supplier != null) {
            return new SupplierDto(
                    supplier.getSupplierId(),
                    supplier.getName(),
                    supplier.getContact(),
                    supplier.getEmail(),
                    supplier.getAddress()
            );
        }
        return null;
    }

    @Override
    public List<SupplierDto> getAllSuppliers() throws SQLException, ClassNotFoundException {
        List<Supplier> suppliers = supplierDAO.getAll();
        List<SupplierDto> dtoList = new ArrayList<>();
        for (Supplier s : suppliers) {
            dtoList.add(new SupplierDto(
                    s.getSupplierId(),
                    s.getName(),
                    s.getContact(),
                    s.getEmail(),
                    s.getAddress()
            ));
        }
        return dtoList;
    }

    @Override
    public String generateNewSupplierId() throws SQLException, ClassNotFoundException {
        return supplierDAO.generateNewId();
    }

    @Override
    public List<String> getAllSupplierIds() throws SQLException, ClassNotFoundException {
        return supplierDAO.getAllSupplierIds();
    }
}
