package lk.ijse.tailorshop.dao.custom.impl;

import lk.ijse.tailorshop.dao.SQLUtil;
import lk.ijse.tailorshop.dao.custom.CustomerDAO;
import lk.ijse.tailorshop.dto.CustomerDto;
//import lk.ijse.tailorshop.util.CrudUtil;
import lk.ijse.tailorshop.DBConnection.DBConnection;
import lk.ijse.tailorshop.entity.Customer;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;


public class CustomerDAOImpl implements CustomerDAO {


    /**
     * Save a new customer to the database.
     */
    @Override
    public  boolean save(Customer entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("INSERT INTO Customer (Customer_ID, Name, Contact, Address, Join_Date) VALUES (?, ?, ?, ?, ?)"
        ,entity.getCustomerId(),entity.getName(),entity.getContact(), entity.getAddress(),entity.getJoinDate());


//        String sql = "INSERT INTO Customer (Customer_ID, Name, Contact, Address, Join_Date) VALUES (?, ?, ?, ?, ?)";
//        return CrudUtil.execute(sql,
//                customer.getCustomerId(),
//                customer.getName(),
//                customer.getContact(),
//                customer.getAddress(),
//                customer.getJoinDate() != null ? Date.valueOf(customer.getJoinDate()) : null
//        );
    }

    /**
     * Update existing customer details.
     */@Override
    public  boolean update(Customer entity) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("UPDATE Customer SET Name=?, Contact=?, Address=?, Join_Date=? WHERE Customer_ID=?"
        ,entity.getName(),entity.getContact(),entity.getAddress(),entity.getJoinDate(),entity.getCustomerId());
//        String sql = "UPDATE Customer SET Name=?, Contact=?, Address=?, Join_Date=? WHERE Customer_ID=?";
//        return CrudUtil.execute(sql,
//                customer.getName(),
//                customer.getContact(),
//                customer.getAddress(),
//                customer.getJoinDate() != null ? Date.valueOf(customer.getJoinDate()) : null,
//                customer.getCustomerId()
//        );
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    /**
     * Delete customer by ID.
     */
    @Override
    public  boolean delete(String customerId) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("DELETE FROM Customer WHERE Customer_ID=?"
        ,customerId);
//        String sql = "DELETE FROM Customer WHERE Customer_ID=?";
//        return CrudUtil.execute(sql, customerId);
    }

    /**
     * Search customer by ID.
     */
    @Override
    public Customer  search(String customerId) throws SQLException, ClassNotFoundException {

        ResultSet rst = SQLUtil.executeQuery("SELECT * FROM Customer WHERE Customer_ID=?", customerId);
//        rst.next();
        if (rst.next()) {
            Date joinDate = rst.getDate("Join_Date");
            LocalDate localJoinDate = (joinDate != null) ? joinDate.toLocalDate() : null;
            return new Customer(customerId + "", rst.getString("Customer_ID"),
                    rst.getString("Name"),
                    rst.getString("Contact"),
                    rst.getString("Address"),
                    localJoinDate

            );


//        String sql = "SELECT * FROM Customer WHERE Customer_ID=?";
//        ResultSet rs = CrudUtil.execute(sql, customerId);
//
//        if (rs.next()) {
//            Date joinDate = rs.getDate("Join_Date");
//            LocalDate localJoinDate = (joinDate != null) ? joinDate.toLocalDate() : null;
//
//            return new CustomerDto(
//                    rs.getString("Customer_ID"),
//                    rs.getString("Name"),
//                    rs.getString("Contact"),
//                    rs.getString("Address"),
//                    localJoinDate
//            );
//        }
//        return null;
        }
        return null;
    }

    /**
     * Get all customers.
     */

        @Override
        public ArrayList<Customer> getAll() throws SQLException, ClassNotFoundException {
       ResultSet rst =SQLUtil.executeQuery("SELECT * FROM Customer");
       ArrayList<Customer> customers = new ArrayList<>();
       while(rst.next()){
           Date joinDate = rst.getDate("Join_Date");
           LocalDate localJoinDate = (joinDate != null) ? joinDate.toLocalDate() : null;
           Customer entity= new Customer(rst.getString("Customer_ID"),rst.getString("Name"),rst.getString("Address"),rst.getString("Contact"),localJoinDate);
           customers.add(entity);
       }
       return customers;

        }




//        String sql = "SELECT * FROM Customer";
//        ResultSet rs = CrudUtil.execute(sql);
//
//        ArrayList<CustomerDto> allCustomers = new ArrayList<>();
//
//        while (rs.next()) {
//            Date joinDate = rs.getDate("Join_Date");
//            LocalDate localJoinDate = (joinDate != null) ? joinDate.toLocalDate() : null;
//
//            allCustomers.add(new CustomerDto(
//                    rs.getString("Customer_ID"),
//                    rs.getString("Name"),
//                    rs.getString("Contact"),
//                    rs.getString("Address"),
//                    localJoinDate
//            ));
//        }
//        return allCustomers;


@Override
    public  String generateNewId() throws SQLException, ClassNotFoundException {

        ResultSet rst = SQLUtil.executeQuery("SELECT Customer_ID FROM Customer ORDER BY Customer_ID DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1); // e.g. "C005"
            int newIdNum = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("C%03d", newIdNum); // e.g. C006
        } else {
            return "C001";
        }
        }

//        String sql = "SELECT Customer_ID FROM Customer ORDER BY Customer_ID DESC LIMIT 1";
//        ResultSet rs = CrudUtil.execute(sql);
//
//        if (rs.next()) {
//            String lastId = rs.getString(1); // e.g. "C005"
//            int newIdNum = Integer.parseInt(lastId.substring(1)) + 1;
//            return String.format("C%03d", newIdNum); // e.g. C006
//        } else {
//            return "C001";
//        }


    // CustomerModel.java

        public  List<String> getAllCustomerIds() throws SQLException, ClassNotFoundException {

            ResultSet rst = SQLUtil.executeQuery("SELECT Customer_ID FROM Customer");
                        List<String> ids = new ArrayList<>();
            while (rst.next()) {
                ids.add(rst.getString("Customer_ID"));
            }
            return ids;

//            Connection con = DBConnection.getDbConnection().getConnection();
//            String sql = "SELECT Customer_ID FROM Customer";
//            PreparedStatement pstm = con.prepareStatement(sql);
//            ResultSet rs = pstm.executeQuery();
//
//            List<String> ids = new ArrayList<>();
//            while (rs.next()) {
//                ids.add(rs.getString("Customer_ID"));
//            }
//            return ids;
        }


}
