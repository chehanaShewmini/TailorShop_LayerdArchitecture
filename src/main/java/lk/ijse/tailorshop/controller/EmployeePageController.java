package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.EmployeeBO;
import lk.ijse.tailorshop.dto.EmployeeDto;
import lk.ijse.tailorshop.dto.tm.EmployeeTM;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class EmployeePageController {

    @FXML
    private TextField txtEmployeeId;

    @FXML
    private TextField txtName;

    @FXML
    private ComboBox<String> cmbRole;

    @FXML
    private TextField txtContact;

    @FXML
    private TextField txtAddress;

    @FXML
    private TableColumn<EmployeeTM, String> colEmpId;

    @FXML
    private TableColumn<EmployeeTM, String> colName;

    @FXML
    private TableColumn<EmployeeTM, String> colRole;

    @FXML
    private TableColumn<EmployeeTM, String> colContact;

    @FXML
    private TableColumn<EmployeeTM, String> colAddress;

    @FXML
    private TableView<EmployeeTM> tblEmployee;


    EmployeeBO employeeBO = (EmployeeBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.EMPLOYEE);

    public void initialize() {
        setCellValueFactory();
        loadEmployeeData();
        loadRoles();
        generateNewEmployeeId();
    }

    private void setCellValueFactory() {
        colEmpId.setCellValueFactory(cellData -> cellData.getValue().employeeIdProperty());
        colName.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        colRole.setCellValueFactory(cellData -> cellData.getValue().roleProperty());
        colContact.setCellValueFactory(cellData -> cellData.getValue().contactProperty());
        colAddress.setCellValueFactory(cellData -> cellData.getValue().addressProperty());
    }

    private void loadRoles() {
        cmbRole.setItems(FXCollections.observableArrayList(
                "Men_Tailor",
                "Ladies_Tailor",
                "Embroidery_Artist",
                "Helper"
        ));
    }

    private void loadEmployeeData() {
        try {
            List<EmployeeDto> employeeList = employeeBO.getAllEmployees();
            ObservableList<EmployeeTM> obList = FXCollections.observableArrayList();

            for (EmployeeDto dto : employeeList) {
                obList.add(new EmployeeTM(
                        dto.getEmployeeId(),
                        dto.getName(),
                        dto.getRole(),
                        dto.getContact(),
                        dto.getAddress()
                ));
            }

            tblEmployee.setItems(obList);
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load employee data!").show();
            e.printStackTrace();
        }
    }

    private void generateNewEmployeeId() {
        try {
            String nextId = employeeBO.generateNewEmployeeId();
            txtEmployeeId.setText(nextId);
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to generate ID!").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction() {
        EmployeeDto dto = new EmployeeDto(
                txtEmployeeId.getText(),
                txtName.getText(),
                cmbRole.getValue(),
                txtContact.getText(),
                txtAddress.getText()
        );

        try {
            boolean saved = employeeBO.saveEmployee(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Employee saved!").show();
                clearFields();
                loadEmployeeData();
                generateNewEmployeeId();
            } else {
                new Alert(Alert.AlertType.WARNING, "Save failed!").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to save employee!").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction() {
        EmployeeDto dto = new EmployeeDto(
                txtEmployeeId.getText(),
                txtName.getText(),
                cmbRole.getValue(),
                txtContact.getText(),
                txtAddress.getText()
        );

        try {
            boolean updated = employeeBO.updateEmployee(dto); // ✅ instance method
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Employee updated!").show();
                clearFields();
                loadEmployeeData();
                generateNewEmployeeId();
            } else {
                new Alert(Alert.AlertType.WARNING, "Update failed!").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to update employee!").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction() {
        String id = txtEmployeeId.getText();

        if (id.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select an employee to delete!").show();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure to delete?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                boolean deleted = employeeBO.deleteEmployee(id); // ✅ instance method
                if (deleted) {
                    new Alert(Alert.AlertType.INFORMATION, "Deleted!").show();
                    clearFields();
                    loadEmployeeData();
                    generateNewEmployeeId();
                } else {
                    new Alert(Alert.AlertType.WARNING, "Delete failed!").show();
                }
            } catch (SQLException | ClassNotFoundException e) {
                new Alert(Alert.AlertType.ERROR, "Failed to delete employee!").show();
                e.printStackTrace();
            }
        }
    }

    @FXML
    void btnResetOnAction() {
        clearFields();
        generateNewEmployeeId();
    }

    private void clearFields() {
        txtName.clear();
        txtContact.clear();
        txtAddress.clear();
        cmbRole.getSelectionModel().clearSelection();
    }

    @FXML
    void onClickTable(MouseEvent event) {
        EmployeeTM selected = tblEmployee.getSelectionModel().getSelectedItem();

        if (selected != null) {
            txtEmployeeId.setText(selected.getEmployeeId());
            txtName.setText(selected.getName());
            cmbRole.setValue(selected.getRole());
            txtContact.setText(selected.getContact());
            txtAddress.setText(selected.getAddress());
        }
    }
}
