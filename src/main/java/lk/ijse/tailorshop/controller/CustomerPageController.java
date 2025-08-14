package lk.ijse.tailorshop.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Alert;
import javafx.event.ActionEvent;
import javafx.util.StringConverter;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.SQLException;
import java.util.ArrayList;

import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.CustomerBO;
import lk.ijse.tailorshop.dao.custom.impl.CustomerDAOImpl;
import lk.ijse.tailorshop.dto.CustomerDto;
import lk.ijse.tailorshop.dto.tm.CustomerTM;

public class CustomerPageController {

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtContact;

    @FXML
    private TextField txtAddress;

    @FXML
    private DatePicker dpJoinDate;

    @FXML
    private TableView<CustomerTM> tblCustomer;

    @FXML
    private TableColumn<CustomerTM, String> colCusId;

    @FXML
    private TableColumn<CustomerTM, String> colName;

    @FXML
    private TableColumn<CustomerTM, String> colContact;

    @FXML
    private TableColumn<CustomerTM, String> colAddress;

    @FXML
    private TableColumn<CustomerTM, String> colJoinDate;


     CustomerBO customerBO = (CustomerBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.CUSTOMER);

    @FXML
    public void initialize() {
        colCusId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colJoinDate.setCellValueFactory(new PropertyValueFactory<>("joinDate"));


        dpJoinDate.setConverter(new StringConverter<LocalDate>() {
            private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            @Override
            public String toString(LocalDate date) {
                return (date != null) ? dtf.format(date) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty()) ? LocalDate.parse(string, dtf) : null;
            }
        });

        loadAllCustomers();
        generateNewCustomerId();
    }

    private void loadAllCustomers() {
        try {
            ArrayList<CustomerDto> allCustomers = customerBO.getAllCustomers();
            ObservableList<CustomerTM> customerTMS = FXCollections.observableArrayList();

            for (CustomerDto c : allCustomers) {
                customerTMS.add(new CustomerTM(
                        c.getCustomerId(),
                        c.getName(),
                        c.getContact(),
                        c.getAddress(),
                        c.getJoinDate().toString()  // Assuming joinDate is LocalDate in DTO
                ));
            }
            tblCustomer.setItems(customerTMS);
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load customers").show();
            e.printStackTrace();
        }
    }

    private void clearFieldsAndGenerateIds() {
        txtName.clear();
        txtContact.clear();
        txtAddress.clear();
        dpJoinDate.setValue(null);
        generateNewCustomerId();
    }

    private void generateNewCustomerId() {
        try {
            String newId = customerBO.generateNewCustomerId();
            txtCustomerId.setText(newId);
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to generate Customer ID").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        String id = txtCustomerId.getText();
        String name = txtName.getText();
        String contact = txtContact.getText();
        String address = txtAddress.getText();
        LocalDate joinDate = dpJoinDate.getValue();

        if (name.isEmpty() || contact.isEmpty() || address.isEmpty() || joinDate == null) {
            new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
            return;
        }

        CustomerDto customer = new CustomerDto(id, name, contact, address, joinDate);

        try {
            boolean saved = customerBO.saveCustomer(customer);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Customer saved successfully!").show();
                loadAllCustomers();
                clearFieldsAndGenerateIds();
            } else {
                new Alert(Alert.AlertType.WARNING, "Customer not saved!").show();
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                new Alert(Alert.AlertType.ERROR, "Duplicate contact!").show();
            } else {
                new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            }
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        String id = txtCustomerId.getText();
        String name = txtName.getText();
        String contact = txtContact.getText();
        String address = txtAddress.getText();
        LocalDate joinDate = dpJoinDate.getValue();

        if (name.isEmpty() || contact.isEmpty() || address.isEmpty() || joinDate == null) {
            new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
            return;
        }

        CustomerDto customer = new CustomerDto(id, name, contact, address, joinDate);

        try {
            boolean updated = customerBO.updateCustomer(customer);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Customer updated!").show();
                loadAllCustomers();
                clearFieldsAndGenerateIds();
            } else {
                new Alert(Alert.AlertType.WARNING, "Update failed!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String id = txtCustomerId.getText();

        if (id.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select a customer to delete!").show();
            return;
        }

        try {
            boolean deleted = customerBO.deleteCustomer(id);  // Make sure this method exists in CustomerModel
            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Customer deleted successfully!").show();
                loadAllCustomers();  // Refresh table
                clearFieldsAndGenerateIds();
            } else {
                new Alert(Alert.AlertType.WARNING, "Delete failed!").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        // clear all the input fields and generate new customer id, for example:
        txtName.clear();
        txtContact.clear();
        txtAddress.clear();
        dpJoinDate.setValue(null);
        generateNewCustomerId();
    }


    @FXML
    void onClickTable() {
        CustomerTM selected = tblCustomer.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtCustomerId.setText(selected.getCustomerId());
            txtName.setText(selected.getName());
            txtContact.setText(selected.getContact());
            txtAddress.setText(selected.getAddress());

            // Parse joinDate String from TM to LocalDate for DatePicker
            dpJoinDate.setValue(LocalDate.parse(selected.getJoinDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        }
    }
}
