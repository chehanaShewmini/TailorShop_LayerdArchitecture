package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.PaymentBO;
import lk.ijse.tailorshop.dto.PaymentDto;
import lk.ijse.tailorshop.dto.tm.PaymentTM;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PaymentPageController {

    @FXML
    private TextField txtPaymentId;

    @FXML
    private ComboBox<String> cmbOrderId;

    @FXML
    private TextField txtPaidAmount;

    @FXML
    private DatePicker dpPaymentDate;

    @FXML
    private ComboBox<String> cmbMethod;

    @FXML
    private ComboBox<String> cmbType;

    @FXML
    private TableView<PaymentTM> tblPayment;

    @FXML
    private TableColumn<PaymentTM, String> colPaymentId;

    @FXML
    private TableColumn<PaymentTM, String> colOrderId;

    @FXML
    private TableColumn<PaymentTM, Double> colPaidAmount;

    @FXML
    private TableColumn<PaymentTM, LocalDate> colPaymentDate;

    @FXML
    private TableColumn<PaymentTM, String> colMethod;

    @FXML
    private TableColumn<PaymentTM, String> colType;

    private String selectedPaymentId;

    // Fixed: Use instance, not static
    private final PaymentBO paymentBO = (PaymentBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.PAYMENT);

    @FXML
    public void initialize() {
        setCellValueFactory();
        setComboBoxValues();
        loadPaymentId();
        loadOrderIds();
        loadPaymentData();
    }

    private void setComboBoxValues() {
        cmbMethod.setItems(FXCollections.observableArrayList("Cash", "Card", "Bank Transfer"));
        cmbType.setItems(FXCollections.observableArrayList("Advance", "Balance", "Full"));
    }

    private void setCellValueFactory() {
        colPaymentId.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getPaymentId()));
        colOrderId.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getOrderId()));
        colPaidAmount.setCellValueFactory(cell -> new javafx.beans.property.SimpleDoubleProperty(cell.getValue().getPaidAmount()).asObject());
        colPaymentDate.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getPaymentDate()));
        colMethod.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getMethod()));
        colType.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getType()));
    }

    private void loadPaymentId() {
        try {
            txtPaymentId.setText(paymentBO.generateNewPaymentId());
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void loadOrderIds() {
        try {
            List<String> ids = paymentBO.getAllOrderIds();
            cmbOrderId.setItems(FXCollections.observableArrayList(ids));
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void loadPaymentData() {
        try {
            List<PaymentDto> paymentList = paymentBO.getAllPayments();
            ObservableList<PaymentTM> obList = FXCollections.observableArrayList();

            for (PaymentDto dto : paymentList) {
                obList.add(new PaymentTM(
                        dto.getPaymentId(),
                        dto.getOrderId(),
                        dto.getPaidAmount(),
                        dto.getPaymentDate(),
                        dto.getMethod(),
                        dto.getType()
                ));
            }
            tblPayment.setItems(obList);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction() {
        try {
            String paymentId = txtPaymentId.getText();
            String orderId = cmbOrderId.getValue();
            double paidAmount = Double.parseDouble(txtPaidAmount.getText());
            LocalDate paymentDate = dpPaymentDate.getValue();
            String method = cmbMethod.getValue();
            String type = cmbType.getValue();

            PaymentDto dto = new PaymentDto(paymentId, orderId, paidAmount, paymentDate, method, type);

            boolean isSaved = paymentBO.savePayment(dto);
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Saved!").show();
                loadPaymentId();
                loadPaymentData();
                clearFields();
            } else {
                new Alert(Alert.AlertType.ERROR, "Save Failed!").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnUpdateOnAction() {
        if (selectedPaymentId == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a payment from the table!").show();
            return;
        }

        try {
            String orderId = cmbOrderId.getValue();
            double paidAmount = Double.parseDouble(txtPaidAmount.getText());
            LocalDate paymentDate = dpPaymentDate.getValue();
            String method = cmbMethod.getValue();
            String type = cmbType.getValue();

            PaymentDto dto = new PaymentDto(selectedPaymentId, orderId, paidAmount, paymentDate, method, type);

            boolean isUpdated = paymentBO.updatePayment(dto);
            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Updated!").show();
                loadPaymentData();
                clearFields();
                loadPaymentId();
                selectedPaymentId = null;
            } else {
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnDeleteOnAction() {
        if (selectedPaymentId == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a payment from the table!").show();
            return;
        }

        try {
            boolean isDeleted = paymentBO.deletePayment(selectedPaymentId);
            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Deleted!").show();
                loadPaymentData();
                clearFields();
                loadPaymentId();
                selectedPaymentId = null;
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnResetOnAction() {
        clearFields();
        loadPaymentId();
        selectedPaymentId = null;
    }

    private void clearFields() {
        txtPaidAmount.clear();
        cmbOrderId.getSelectionModel().clearSelection();
        cmbMethod.getSelectionModel().clearSelection();
        cmbType.getSelectionModel().clearSelection();
        dpPaymentDate.setValue(null);
    }

    @FXML
    void onClickTable(MouseEvent event) {
        PaymentTM selected = tblPayment.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selectedPaymentId = selected.getPaymentId();
            txtPaymentId.setText(selected.getPaymentId());
            cmbOrderId.setValue(selected.getOrderId());
            txtPaidAmount.setText(String.valueOf(selected.getPaidAmount()));
            dpPaymentDate.setValue(selected.getPaymentDate());
            cmbMethod.setValue(selected.getMethod());
            cmbType.setValue(selected.getType());
        }
    }
}
