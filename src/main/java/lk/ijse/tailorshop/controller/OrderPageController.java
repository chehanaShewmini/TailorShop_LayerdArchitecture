package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.event.ActionEvent;
import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.EmployeeBO;
import lk.ijse.tailorshop.bo.custom.OrderBO;
import lk.ijse.tailorshop.dto.OrderDto;
import lk.ijse.tailorshop.dto.tm.OrderTM;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class OrderPageController {

    @FXML private TextField txtOrderId;
    @FXML private ComboBox<String> cmbCustomerId;
    @FXML private DatePicker dpOrderDate;
    @FXML private DatePicker dpDueDate;
    @FXML private ComboBox<String> cmbOrderType;
    @FXML private ComboBox<String> cmbEmployeeId;
    @FXML private TextField txtTotalAmount;
    @FXML private ComboBox<String> cmbStatus;

    @FXML private TableView<OrderTM> tblOrders;
    @FXML private TableColumn<OrderTM, String> colOrderId;
    @FXML private TableColumn<OrderTM, String> colCustomerId;
    @FXML private TableColumn<OrderTM, LocalDate> colOrderDate;
    @FXML private TableColumn<OrderTM, LocalDate> colDueDate;
    @FXML private TableColumn<OrderTM, String> colOrderType;
    @FXML private TableColumn<OrderTM, String> colEmployeeId;
    @FXML private TableColumn<OrderTM, Double> colTotal;
    @FXML private TableColumn<OrderTM, String> colStatus;

    private final ObservableList<OrderTM> orderList = FXCollections.observableArrayList();

    private final OrderBO orderBO = (OrderBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.ORDER);
    private final EmployeeBO employeeBO = (EmployeeBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.EMPLOYEE);

    @FXML
    public void initialize() {
        setCellValueFactories();
        loadCustomerIds();
        loadOrderTypes();
        loadStatusOptions();
        loadAllOrders();
        generateNextOrderId();
    }

    private void setCellValueFactories() {
        colOrderId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getOrderId()));
        colCustomerId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCustomerId()));
        colOrderDate.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getOrderDate()));
        colDueDate.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getDueDate()));
        colOrderType.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getOrderType()));
        colEmployeeId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEmployeeId()));
        colTotal.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getTotalAmount()));
        colStatus.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getStatus()));
    }

    private void loadCustomerIds() {
        try {
            List<String> ids = orderBO.getAllOrderIds(); // or customerBO.getAllCustomerIds() if you have CustomerBO
            cmbCustomerId.setItems(FXCollections.observableArrayList(ids));
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load customer IDs").show();
        }
    }

    private void loadOrderTypes() {
        cmbOrderType.setItems(FXCollections.observableArrayList("Men", "Women", "Embroidery", "Alteration"));
    }

    private void loadStatusOptions() {
        cmbStatus.setItems(FXCollections.observableArrayList("Pending", "In Progress", "Completed", "Cancelled"));
        cmbStatus.setValue("Pending");
    }

    @FXML
    private void onOrderTypeSelected(ActionEvent event) {
        String selectedType = cmbOrderType.getValue();
        if (selectedType != null) {
            loadEmployeeIdsByOrderType(selectedType);
        }
    }

    private void loadEmployeeIdsByOrderType(String orderType) {
        cmbEmployeeId.getItems().clear();
        String role = switch (orderType) {
            case "Men" -> "Men_Tailor";
            case "Women" -> "Ladies_Tailor";
            case "Embroidery" -> "Embroidery_Artist";
            case "Alteration" -> "Men_Tailor"; // default role
            default -> "";
        };

        try {
            List<String> employeeIds = employeeBO.getEmployeeIdsByRole(role);
            cmbEmployeeId.setItems(FXCollections.observableArrayList(employeeIds));
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load employee IDs").show();
        }
    }

    private void generateNextOrderId() {
        try {
            String nextId = orderBO.generateNewOrderId();
            txtOrderId.setText(nextId != null ? nextId : "O001");
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to generate next Order ID").show();
        }
    }

    private void loadAllOrders() {
        try {
            List<OrderDto> all = orderBO.getAllOrders();
            orderList.clear();
            for (OrderDto dto : all) {
                orderList.add(new OrderTM(
                        dto.getOrderId(),
                        dto.getCustomerId(),
                        dto.getOrderDate(),
                        dto.getDueDate(),
                        dto.getOrderType(),
                        dto.getEmployeeId(),
                        dto.getTotalAmount(),
                        dto.getStatus()
                ));
            }
            tblOrders.setItems(orderList);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load orders").show();
        }
    }

    @FXML
    private void btnSaveOnAction() {
        OrderDto dto = getOrderDtoFromFields();
        try {
            boolean saved = orderBO.saveOrder(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Order saved").show();
                loadAllOrders();
                clearFields();
                generateNextOrderId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Save failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error saving order").show();
        }
    }

    @FXML
    private void btnUpdateOnAction() {
        OrderDto dto = getOrderDtoFromFields();
        try {
            boolean updated = orderBO.updateOrder(dto);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Order updated").show();
                loadAllOrders();
                clearFields();
                generateNextOrderId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating order").show();
        }
    }

    @FXML
    private void btnDeleteOnAction() {
        String orderId = txtOrderId.getText();
        if (orderId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Select an order first").show();
            return;
        }
        try {
            boolean deleted = orderBO.deleteOrder(orderId);
            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Order deleted").show();
                loadAllOrders();
                clearFields();
                generateNextOrderId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error deleting order").show();
        }
    }

    @FXML
    private void btnResetOnAction() {
        clearFields();
        generateNextOrderId();
    }

    private void clearFields() {
        txtOrderId.clear();
        cmbCustomerId.setValue(null);
        cmbOrderType.setValue(null);
        cmbEmployeeId.setValue(null);
        dpOrderDate.setValue(null);
        dpDueDate.setValue(null);
        txtTotalAmount.clear();
        cmbStatus.setValue("Pending");
        tblOrders.getSelectionModel().clearSelection();
    }

    @FXML
    private void onClickTable(MouseEvent event) {
        OrderTM selected = tblOrders.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtOrderId.setText(selected.getOrderId());
            cmbCustomerId.setValue(selected.getCustomerId());
            dpOrderDate.setValue(selected.getOrderDate());
            dpDueDate.setValue(selected.getDueDate());
            cmbOrderType.setValue(selected.getOrderType());
            cmbEmployeeId.setValue(selected.getEmployeeId());
            txtTotalAmount.setText(String.valueOf(selected.getTotalAmount()));
            cmbStatus.setValue(selected.getStatus());
        }
    }

    private OrderDto getOrderDtoFromFields() {
        return new OrderDto(
                txtOrderId.getText(),
                cmbCustomerId.getValue(),
                dpOrderDate.getValue(),
                dpDueDate.getValue(),
                cmbOrderType.getValue(),
                cmbEmployeeId.getValue(),
                Double.parseDouble(txtTotalAmount.getText()),
                cmbStatus.getValue()
        );
    }
}
