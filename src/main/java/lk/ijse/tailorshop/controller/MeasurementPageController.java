package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.event.ActionEvent;
import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.CustomerBO;
import lk.ijse.tailorshop.bo.custom.MeasurementsBO;
import lk.ijse.tailorshop.dto.MeasurementsDto;
import lk.ijse.tailorshop.dto.tm.MeasurementsTM;

import java.sql.SQLException;
import java.util.List;

public class MeasurementPageController {

    @FXML private TextField txtMeasurementId;
    @FXML private ComboBox<String> cmbCustomerId;
    @FXML private TextField txtChest;
    @FXML private TextField txtWaist;
    @FXML private TextField txtHip;
    @FXML private TextField txtShoulder;
    @FXML private TextField txtSleeveLength;
    @FXML private TextField txtLength;
    @FXML private TextField txtNeck;
    @FXML private TextArea txtNotes;

    @FXML private TableColumn<MeasurementsTM, String> colMeasurementId;
    @FXML private TableColumn<MeasurementsTM, String> colCustomerId;
    @FXML private TableColumn<MeasurementsTM, Double> colChest;
    @FXML private TableColumn<MeasurementsTM, Double> colWaist;
    @FXML private TableColumn<MeasurementsTM, Double> colHip;
    @FXML private TableColumn<MeasurementsTM, Double> colShoulder;
    @FXML private TableColumn<MeasurementsTM, Double> colSleeveLength;
    @FXML private TableColumn<MeasurementsTM, Double> colLength;
    @FXML private TableColumn<MeasurementsTM, Double> colNeck;
    @FXML private TableColumn<MeasurementsTM, String> colNotes;

    @FXML private TableView<MeasurementsTM> tblMeasurement;

    private final ObservableList<MeasurementsTM> measurementList = FXCollections.observableArrayList();

      MeasurementsBO measurementsBO = (MeasurementsBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.MEASUREMENTS);
      CustomerBO customerBO = (CustomerBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.CUSTOMER);

    @FXML
    public void initialize() {
        loadCustomerIds();
        setCellValueFactories();
        loadMeasurementsToTable();
        setNextMeasurementId();
    }

    private void setNextMeasurementId() {
        try {
            String nextId = measurementsBO.generateNewMeasurementId();
            txtMeasurementId.setText(nextId);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to generate next measurement ID").show();
        }
    }

    private void loadCustomerIds() {
        try {
            List<String> ids = customerBO.getAllCustomerIds();
            cmbCustomerId.setItems(FXCollections.observableArrayList(ids));
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load customer IDs").show();
        }
    }

    private void setCellValueFactories() {
        colMeasurementId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getMeasurementId()));
        colCustomerId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCustomerId()));
        colChest.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getChest()).asObject());
        colWaist.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getWaist()).asObject());
        colHip.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getHip()).asObject());
        colShoulder.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getShoulder()).asObject());
        colSleeveLength.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getSleeveLength()).asObject());
        colLength.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getLength()).asObject());
        colNeck.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getNeck()).asObject());
        colNotes.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNotes()));
    }

    private void loadMeasurementsToTable() {
        try {
            List<MeasurementsDto> all = measurementsBO.getAllMeasurements();
            measurementList.clear();
            for (MeasurementsDto dto : all) {
                measurementList.add(new MeasurementsTM(
                        dto.getMeasurementId(),
                        dto.getCustomerId(),
                        dto.getChest(),
                        dto.getWaist(),
                        dto.getHip(),
                        dto.getShoulder(),
                        dto.getSleeveLength(),
                        dto.getLength(),
                        dto.getNeck(),
                        dto.getNotes()
                ));
            }
            tblMeasurement.setItems(measurementList);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load measurements").show();
        }
    }

    @FXML
    private void btnSaveOnAction() {
        MeasurementsDto dto = getMeasurementDtoFromFields();
        try {
            boolean saved = measurementsBO.saveMeasurement(dto);
            if (saved) {
                new Alert(Alert.AlertType.INFORMATION, "Measurement saved").show();
                loadMeasurementsToTable();
                clearFields();
                setNextMeasurementId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Save failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error saving data").show();
        }
    }

    @FXML
    private void btnUpdateOnAction() {
        MeasurementsDto dto = getMeasurementDtoFromFields();
        try {
            boolean updated = measurementsBO.updateMeasurement(dto);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "Measurement updated").show();
                loadMeasurementsToTable();
                clearFields();
                setNextMeasurementId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating data").show();
        }
    }

    @FXML
    private void btnDeleteOnAction() {
        String id = txtMeasurementId.getText();
        try {
            boolean deleted = measurementsBO.deleteMeasurement(id);
            if (deleted) {
                new Alert(Alert.AlertType.INFORMATION, "Measurement deleted").show();
                loadMeasurementsToTable();
                clearFields();
                setNextMeasurementId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error deleting data").show();
        }
    }

    @FXML
    private void btnResetOnAction() {
        clearFields();
        setNextMeasurementId();
    }

    private void clearFields() {
        cmbCustomerId.setValue(null);
        txtChest.clear();
        txtWaist.clear();
        txtHip.clear();
        txtShoulder.clear();
        txtSleeveLength.clear();
        txtLength.clear();
        txtNeck.clear();
        txtNotes.clear();
    }

    @FXML
    private void onClickTable(MouseEvent event) {
        MeasurementsTM selected = tblMeasurement.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtMeasurementId.setText(selected.getMeasurementId());
            cmbCustomerId.setValue(selected.getCustomerId());
            txtChest.setText(String.valueOf(selected.getChest()));
            txtWaist.setText(String.valueOf(selected.getWaist()));
            txtHip.setText(String.valueOf(selected.getHip()));
            txtShoulder.setText(String.valueOf(selected.getShoulder()));
            txtSleeveLength.setText(String.valueOf(selected.getSleeveLength()));
            txtLength.setText(String.valueOf(selected.getLength()));
            txtNeck.setText(String.valueOf(selected.getNeck()));
            txtNotes.setText(selected.getNotes());
        }
    }

    private MeasurementsDto getMeasurementDtoFromFields() {
        return new MeasurementsDto(
                txtMeasurementId.getText(),
                cmbCustomerId.getValue(),
                Double.parseDouble(txtChest.getText()),
                Double.parseDouble(txtWaist.getText()),
                Double.parseDouble(txtHip.getText()),
                Double.parseDouble(txtShoulder.getText()),
                Double.parseDouble(txtSleeveLength.getText()),
                Double.parseDouble(txtLength.getText()),
                Double.parseDouble(txtNeck.getText()),
                txtNotes.getText()
        );
    }

    @FXML
    private void onCustomerIdSelected(ActionEvent event) {
        String selectedCustomerId = cmbCustomerId.getValue();
        try {
            MeasurementsDto dto = measurementsBO.getMeasurementByCustomerId(selectedCustomerId);
            if (dto != null) {
                txtMeasurementId.setText(dto.getMeasurementId());
                txtChest.setText(String.valueOf(dto.getChest()));
                txtWaist.setText(String.valueOf(dto.getWaist()));
                txtHip.setText(String.valueOf(dto.getHip()));
                txtShoulder.setText(String.valueOf(dto.getShoulder()));
                txtSleeveLength.setText(String.valueOf(dto.getSleeveLength()));
                txtLength.setText(String.valueOf(dto.getLength()));
                txtNeck.setText(String.valueOf(dto.getNeck()));
                txtNotes.setText(dto.getNotes());
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load measurements for customer").show();
        }
    }
}
