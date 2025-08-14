package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.SupplierBO;
import lk.ijse.tailorshop.dto.SupplierDto;
import lk.ijse.tailorshop.dto.tm.SupplierTM;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class SupplierPageController {

    @FXML private TextField txtSupplierId;
    @FXML private TextField txtName;
    @FXML private TextField txtContact;
    @FXML private TextField txtEmail;
    @FXML private TextField txtAddress;

    @FXML private TableView<SupplierTM> tblSupplier;
    @FXML private TableColumn<SupplierTM, String> colSupplierId;
    @FXML private TableColumn<SupplierTM, String> colName;
    @FXML private TableColumn<SupplierTM, String> colContact;
    @FXML private TableColumn<SupplierTM, String> colEmail;
    @FXML private TableColumn<SupplierTM, String> colAddress;

    private final ObservableList<SupplierTM> supplierList = FXCollections.observableArrayList();

    private final SupplierBO supplierBO = (SupplierBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.SUPPLIER);

    @FXML
    public void initialize() {
        setCellValueFactories();
        loadAllSuppliers();
        setNextSupplierId();
    }

    private void setCellValueFactories() {
        colSupplierId.setCellValueFactory(cell -> cell.getValue().supplierIdProperty());
        colName.setCellValueFactory(cell -> cell.getValue().nameProperty());
        colContact.setCellValueFactory(cell -> cell.getValue().contactProperty());
        colEmail.setCellValueFactory(cell -> cell.getValue().emailProperty());
        colAddress.setCellValueFactory(cell -> cell.getValue().addressProperty());
    }

    private void setNextSupplierId() {
        try {
            String newId = supplierBO.generateNewSupplierId();
            txtSupplierId.setText(newId);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to generate Supplier ID").show();
        }
    }

    private void loadAllSuppliers() {
        try {
            List<SupplierDto> all = supplierBO.getAllSuppliers();
            supplierList.clear();
            for (SupplierDto dto : all) {
                supplierList.add(new SupplierTM(
                        dto.getSupplierId(),
                        dto.getName(),
                        dto.getContact(),
                        dto.getEmail(),
                        dto.getAddress()
                ));
            }
            tblSupplier.setItems(supplierList);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load supplier data").show();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        SupplierDto dto = new SupplierDto(
                txtSupplierId.getText(),
                txtName.getText(),
                txtContact.getText(),
                txtEmail.getText(),
                txtAddress.getText()
        );

        try {
            boolean saved = supplierBO.addSupplier(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier added successfully").show();
                loadAllSuppliers();
                clearFields();
                setNextSupplierId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add supplier").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error adding supplier").show();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        SupplierTM selected = tblSupplier.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a supplier to update").show();
            return;
        }

        SupplierDto dto = new SupplierDto(
                txtSupplierId.getText(),
                txtName.getText(),
                txtContact.getText(),
                txtEmail.getText(),
                txtAddress.getText()
        );

        try {
            boolean updated = supplierBO.updateSupplier(dto);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier updated successfully").show();
                loadAllSuppliers();
                clearFields();
                setNextSupplierId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update supplier").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating supplier").show();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        SupplierTM selected = tblSupplier.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a supplier to delete").show();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete supplier " + selected.getSupplierId() + "?",
                ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                boolean deleted = supplierBO.deleteSupplier(selected.getSupplierId());
                if (deleted) {
                    new Alert(Alert.AlertType.INFORMATION, "Supplier deleted successfully").show();
                    loadAllSuppliers();
                    clearFields();
                    setNextSupplierId();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Failed to delete supplier").show();
                }
            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error deleting supplier").show();
            }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        clearFields();
        setNextSupplierId();
    }

    @FXML
    void onClickTable(MouseEvent event) {
        SupplierTM selected = tblSupplier.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtSupplierId.setText(selected.getSupplierId());
            txtName.setText(selected.getName());
            txtContact.setText(selected.getContact());
            txtEmail.setText(selected.getEmail());
            txtAddress.setText(selected.getAddress());
        }
    }

    private void clearFields() {
        txtName.clear();
        txtContact.clear();
        txtEmail.clear();
        txtAddress.clear();
        tblSupplier.getSelectionModel().clearSelection();
    }
}
