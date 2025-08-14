package lk.ijse.tailorshop.dao;

import lk.ijse.tailorshop.dao.custom.impl.*;

public class DAOFactory {

    private static DAOFactory daoFactory;

    private DAOFactory() {
    }

    public static DAOFactory getInstance() {
        return (daoFactory == null) ? new
                DAOFactory() : daoFactory;
    }

    public enum DAOTypes {
        CUSTOMER,
        MEASUREMENTS,
        EMPLOYEE,
        ORDER,
        PAYMENT,
        TASK,
        SUPPLIER,
        INVENTORY,
        INVENTORY_SUPPLIER,

    }

    public SuperDAO getDAO(DAOTypes daoType) {
        switch (daoType) {
            case CUSTOMER:
                return new CustomerDAOImpl();
            case MEASUREMENTS:
                return new MeasurementsDAOImpl();
            case EMPLOYEE:
                return new EmployeeDAOImpl();
            case ORDER:
               return new OrderDAOImpl();
            case PAYMENT:
                return new PaymentDAOImpl();
            case TASK:
                return new TaskDAOImpl();
            case SUPPLIER:
                return new SupplierDAOImpl();
            case INVENTORY:
               return new InventoryDAOImpl();
            case INVENTORY_SUPPLIER:
                return new InventorySupplierDAOImpl();

            default:
                return null;
        }

    }
}
