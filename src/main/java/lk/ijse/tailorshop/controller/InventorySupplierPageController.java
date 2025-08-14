package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lk.ijse.tailorshop.bo.custom.InventorySupplierBO;
import lk.ijse.tailorshop.bo.custom.impl.InventorySupplierBOImpl;
import lk.ijse.tailorshop.dto.InventorySupplierDto;
import lk.ijse.tailorshop.dto.tm.InventorySupplierTM;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class InventorySupplierPageController {

    @FXML private ComboBox<String> cmbItemId;
    @FXML private ComboBox<String> cmbSupplierId;
    @FXML private DatePicker dpDate;
    @FXML private TableView<InventorySupplierTM> tblInventorySupplier;
    @FXML private TableColumn<InventorySupplierTM, String> colTransactionId;
    @FXML private TableColumn<InventorySupplierTM, String> colItemId;
    @FXML private TableColumn<InventorySupplierTM, String> colSupplierId;
    @FXML private TableColumn<InventorySupplierTM, Integer> colQuantity;
    @FXML private TableColumn<InventorySupplierTM, LocalDate> colDate;
    @FXML private TextField txtQuantity, txtTransactionId;

    private final InventorySupplierBO inventorySupplierBO = new InventorySupplierBOImpl();

    public void initialize() {
        setCellValueFactory();
        loadComboBoxes();
        loadTable();
        generateNextId();
    }

    private void setCellValueFactory() {
        colTransactionId.setCellValueFactory(cell -> cell.getValue().transactionIdProperty());
        colItemId.setCellValueFactory(cell -> cell.getValue().itemIdProperty());
        colSupplierId.setCellValueFactory(cell -> cell.getValue().supplierIdProperty());
        colQuantity.setCellValueFactory(cell -> cell.getValue().quantityProperty().asObject());
        colDate.setCellValueFactory(cell -> cell.getValue().dateProperty());
    }

    private void loadComboBoxes() {
        try {
            cmbItemId.setItems(FXCollections.observableArrayList(inventorySupplierBO.getItemIds()));
            cmbSupplierId.setItems(FXCollections.observableArrayList(inventorySupplierBO.getSupplierIds()));
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load IDs!").show();
        }
    }

    private void loadTable() {
        try {
            List<InventorySupplierDto> all = inventorySupplierBO.getAllInventorySuppliers();
            ObservableList<InventorySupplierTM> list = FXCollections.observableArrayList();

            for (InventorySupplierDto dto : all) {
                list.add(new InventorySupplierTM(
                        dto.getTransactionId(),
                        dto.getItemId(),
                        dto.getSupplierId(),
                        dto.getQuantity(),
                        dto.getDate()
                ));
            }

            tblInventorySupplier.setItems(list);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load table!").show();
        }
    }

    private void generateNextId() {
        try {
            txtTransactionId.setText(inventorySupplierBO.generateNewTransactionId());
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to generate ID!").show();
        }
    }

    @FXML
    void btnSaveOnAction() {
        try {
            InventorySupplierDto dto = new InventorySupplierDto(
                    txtTransactionId.getText(),
                    cmbItemId.getValue(),
                    cmbSupplierId.getValue(),
                    Integer.parseInt(txtQuantity.getText()),
                    dpDate.getValue()
            );

            boolean isSaved = inventorySupplierBO.saveInventorySupplier(dto);
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Transaction Saved!").show();
                loadTable();
                generateNextId();
                btnResetOnAction();
            } else {
                new Alert(Alert.AlertType.ERROR, "Save Failed!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error while saving!").show();
        }
    }

    @FXML
    void btnUpdateOnAction() {
        try {
            InventorySupplierDto dto = new InventorySupplierDto(
                    txtTransactionId.getText(),
                    cmbItemId.getValue(),
                    cmbSupplierId.getValue(),
                    Integer.parseInt(txtQuantity.getText()),
                    dpDate.getValue()
            );

            boolean isUpdated = inventorySupplierBO.updateInventorySupplier(dto);
            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Transaction Updated!").show();
                loadTable();
                generateNextId();
                btnResetOnAction();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error while updating!").show();
        }
    }

    @FXML
    void btnDeleteOnAction() {
        try {
            String transactionId = txtTransactionId.getText();

            if (transactionId.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please select a transaction to delete!").show();
                return;
            }

            boolean isDeleted = inventorySupplierBO.deleteInventorySupplier(transactionId);
            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Transaction Deleted!").show();
                loadTable();
                generateNextId();
                btnResetOnAction();
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error while deleting!").show();
        }
    }

    @FXML
    void tblInventorySupplierOnMouseClick() {
        InventorySupplierTM selected = tblInventorySupplier.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtTransactionId.setText(selected.getTransactionId());
            cmbItemId.setValue(selected.getItemId());
            cmbSupplierId.setValue(selected.getSupplierId());
            txtQuantity.setText(String.valueOf(selected.getQuantity()));
            dpDate.setValue(selected.getDate());
        }
    }

    @FXML
    void btnResetOnAction() {
        txtTransactionId.clear();
        cmbItemId.getSelectionModel().clearSelection();
        cmbSupplierId.getSelectionModel().clearSelection();
        txtQuantity.clear();
        dpDate.setValue(null);
        generateNextId();
    }
}
