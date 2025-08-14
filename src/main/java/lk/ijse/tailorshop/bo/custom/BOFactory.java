package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.bo.custom.impl.*;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.impl.*;

import java.net.PortUnreachableException;

import static lk.ijse.tailorshop.dao.DAOFactory.DAOTypes.*;

public class BOFactory {
    private static BOFactory boFactory;
    private BOFactory(){}

    public static BOFactory getBoFactory() {
        return (boFactory == null) ? new
                BOFactory() : boFactory;
    }

    public enum BOTypes{
        CUSTOMER,
        EMPLOYEE,
        INVENTORY,
        INVENTORY_SUPPLIER,
        MEASUREMENTS,
        ORDER,
        PAYMENT,
        SUPPLIER,
        TASK

    }
    public SuperBO getBO (BOTypes boTypes){
        switch (boTypes){
            case CUSTOMER :
                return new CustomerBOImpl();
            case EMPLOYEE:
                return new EmployeeBOImpl();
            case INVENTORY:
                return new InventoryBOImpl();
            case  INVENTORY_SUPPLIER:
                return new InventorySupplierBOImpl();
            case MEASUREMENTS:
                return new MeasurementsBOImpl();
            case ORDER:
                return new OrderBOImpl();
            case PAYMENT:
                return new PaymentBOImpl();
            case SUPPLIER:
                return new SupplierBOImpl();
            case TASK:
                return new TaskBOImpl();
            default:
                return null;
        }
    }

}
