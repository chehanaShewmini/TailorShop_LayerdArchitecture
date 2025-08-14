package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.InventoryBO;
import lk.ijse.tailorshop.dto.InventoryDto;
import lk.ijse.tailorshop.dto.tm.InventoryTM;

import java.sql.SQLException;
import java.util.List;

public class InventoryPageController {

    @FXML
    private TextField txtItemId;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtDescription;
    @FXML
    private TextField txtQty;
    @FXML
    private TextField txtUnitPrice;

    @FXML
    private TableView<InventoryTM> tblInventory;
    @FXML
    private TableColumn<InventoryTM, String> colItemId;
    @FXML
    private TableColumn<InventoryTM, String> colName;
    @FXML
    private TableColumn<InventoryTM, String> colDescription;
    @FXML
    private TableColumn<InventoryTM, Integer> colQty;
    @FXML
    private TableColumn<InventoryTM, Double> colUnitPrice;

      InventoryBO inventoryBO = (InventoryBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.INVENTORY);

    public void initialize() {
        setCellValueFactory();
        loadAllInventoryItems();
        generateItemId();
    }

    private void setCellValueFactory() {
        colItemId.setCellValueFactory(cellData -> cellData.getValue().itemIdProperty());
        colName.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        colDescription.setCellValueFactory(cellData -> cellData.getValue().descriptionProperty());
        colQty.setCellValueFactory(cellData -> cellData.getValue().quantityProperty().asObject());
        colUnitPrice.setCellValueFactory(cellData -> cellData.getValue().unitPriceProperty().asObject());
    }

    private void generateItemId() {
        try {
            txtItemId.setText(inventoryBO.generateNewInventoryId());
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to generate Item ID").show();
            e.printStackTrace();
        }
    }

    private void loadAllInventoryItems() {
        ObservableList<InventoryTM> obList = FXCollections.observableArrayList();
        try {
            List<InventoryDto> list = inventoryBO.getAllInventory();
            for (InventoryDto dto : list) {
                obList.add(new InventoryTM(
                        dto.getItemId(),
                        dto.getName(),
                        dto.getDescription(),
                        dto.getQuantity(),
                        dto.getUnitPrice()
                ));
            }
            tblInventory.setItems(obList);
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load inventory items").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        InventoryDto dto = getInventoryFormData();
        if (dto == null) return; // validation failed

        try {
            boolean isSaved = inventoryBO.saveInventory(dto);
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Item Saved!").show();
                loadAllInventoryItems();
                btnResetOnAction(null);
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save item").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Error saving item").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        InventoryDto dto = getInventoryFormData();
        if (dto == null) return; // validation failed

        try {
            boolean isUpdated = inventoryBO.updateInventory(dto);
            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Item Updated!").show();
                loadAllInventoryItems();
                btnResetOnAction(null);
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update item").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Error updating item").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String itemId = txtItemId.getText();
        if (itemId.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Select an item to delete").show();
            return;
        }
        try {
            boolean isDeleted = inventoryBO.deleteInventory(itemId);
            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Item Deleted!").show();
                loadAllInventoryItems();
                btnResetOnAction(null);
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to delete item").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Error deleting item").show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        txtName.clear();
        txtDescription.clear();
        txtQty.clear();
        txtUnitPrice.clear();
        generateItemId();
    }

    @FXML
    void onClickTable(MouseEvent event) {
        InventoryTM selected = tblInventory.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtItemId.setText(selected.getItemId());
            txtName.setText(selected.getName());
            txtDescription.setText(selected.getDescription());
            txtQty.setText(String.valueOf(selected.getQuantity()));
            txtUnitPrice.setText(String.valueOf(selected.getUnitPrice()));
        }
    }

    private InventoryDto getInventoryFormData() {
        String itemId = txtItemId.getText();
        String name = txtName.getText();
        String description = txtDescription.getText();
        String qtyText = txtQty.getText();
        String unitPriceText = txtUnitPrice.getText();

        if (name.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Name cannot be empty").show();
            return null;
        }

        int quantity;
        double unitPrice;
        try {
            quantity = Integer.parseInt(qtyText);
            unitPrice = Double.parseDouble(unitPriceText);
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Please enter valid numbers for Quantity and Unit Price").show();
            return null;
        }

        return new InventoryDto(itemId, name, description, quantity, unitPrice);
    }
}
