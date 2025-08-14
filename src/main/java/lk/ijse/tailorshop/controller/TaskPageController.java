package lk.ijse.tailorshop.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import lk.ijse.tailorshop.bo.custom.BOFactory;
import lk.ijse.tailorshop.bo.custom.TaskBO;
import lk.ijse.tailorshop.bo.custom.OrderBO;
import lk.ijse.tailorshop.bo.custom.EmployeeBO;
import lk.ijse.tailorshop.dto.TaskDto;
import lk.ijse.tailorshop.dto.tm.TaskTM;

import java.sql.SQLException;

public class TaskPageController {

    @FXML private TextField txtTaskId;
    @FXML private ComboBox<String> cmbOrderId;
    @FXML private ComboBox<String> cmbEmployeeId;
    @FXML private TextField txtClothingItem;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TextArea txtNotes;
    @FXML private TableView<TaskTM> tblTasks;
    @FXML private TableColumn<TaskTM, String> colTaskId;
    @FXML private TableColumn<TaskTM, String> colOrderId;
    @FXML private TableColumn<TaskTM, String> colClothingItem;
    @FXML private TableColumn<TaskTM, String> colEmployeeId;
    @FXML private TableColumn<TaskTM, String> colStatus;
    @FXML private TableColumn<TaskTM, String> colNotes;

    private final TaskBO taskBO = (TaskBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.TASK);
    private final OrderBO orderBO = (OrderBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.ORDER);
    private final EmployeeBO employeeBO = (EmployeeBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.EMPLOYEE);

    public void initialize() {
        setCellValueFactory();
        loadAllTasks();
        loadOrderIds();
        loadEmployeeIds();
        loadStatusOptions();
        generateTaskId();
        setTableListener();
    }

    private void setCellValueFactory() {
        colTaskId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTaskId()));
        colOrderId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getOrderId()));
        colClothingItem.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getClothingItem()));
        colEmployeeId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEmployeeId()));
        colStatus.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getStatus()));
        colNotes.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNotes()));
    }

    private void loadAllTasks() {
        try {
            ObservableList<TaskTM> obList = FXCollections.observableArrayList();
            for (TaskDto dto : taskBO.getAllTasks()) {
                obList.add(new TaskTM(
                        dto.getTaskId(),
                        dto.getOrderId(),
                        dto.getClothingItem(),
                        dto.getEmployeeId(),
                        dto.getStatus(),
                        dto.getNotes()
                ));
            }
            tblTasks.setItems(obList);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load tasks").show();
        }
    }

    private void loadOrderIds() {
        try {
            cmbOrderId.setItems(FXCollections.observableArrayList(orderBO.getAllOrderIds()));
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load order IDs").show();
        }
    }

    private void loadEmployeeIds() {
        try {
            cmbEmployeeId.setItems(FXCollections.observableArrayList(employeeBO.getAllEmployeeIds()));
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load employee IDs").show();
        }
    }

    private void loadStatusOptions() {
        cmbStatus.setItems(FXCollections.observableArrayList("Not Started", "In Progress", "Completed"));
    }

    private void generateTaskId() {
        try {
            txtTaskId.setText(taskBO.generateTaskId());
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to generate task ID").show();
        }
    }

    @FXML
    private void btnSaveOnAction(ActionEvent event) {
        try {
            TaskDto dto = new TaskDto(
                    txtTaskId.getText(),
                    cmbOrderId.getValue(),
                    txtClothingItem.getText(),
                    cmbEmployeeId.getValue(),
                    cmbStatus.getValue(),
                    txtNotes.getText()
            );
            if (taskBO.saveTask(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Task saved!").show();
                loadAllTasks();
                generateTaskId();
                resetForm();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error saving task").show();
        }
    }

    @FXML
    private void btnUpdateOnAction(ActionEvent event) {
        try {
            TaskDto dto = new TaskDto(
                    txtTaskId.getText(),
                    cmbOrderId.getValue(),
                    txtClothingItem.getText(),
                    cmbEmployeeId.getValue(),
                    cmbStatus.getValue(),
                    txtNotes.getText()
            );
            if (taskBO.updateTask(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Task updated!").show();
                loadAllTasks();
                resetForm();
                generateTaskId();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating task").show();
        }
    }

    @FXML
    private void btnDeleteOnAction(ActionEvent event) {
        String id = txtTaskId.getText();
        try {
            if (taskBO.deleteTask(id)) {
                new Alert(Alert.AlertType.INFORMATION, "Task deleted!").show();
                loadAllTasks();
                resetForm();
                generateTaskId();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error deleting task").show();
        }
    }

    @FXML
    private void btnResetOnAction(ActionEvent event) {
        resetForm();
        generateTaskId();
    }

    private void resetForm() {
        cmbOrderId.setValue(null);
        cmbEmployeeId.setValue(null);
        txtClothingItem.clear();
        cmbStatus.setValue(null);
        txtNotes.clear();
        tblTasks.getSelectionModel().clearSelection();
    }

    private void setTableListener() {
        tblTasks.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtTaskId.setText(newVal.getTaskId());
                cmbOrderId.setValue(newVal.getOrderId());
                txtClothingItem.setText(newVal.getClothingItem());
                cmbEmployeeId.setValue(newVal.getEmployeeId());
                cmbStatus.setValue(newVal.getStatus());
                txtNotes.setText(newVal.getNotes());
            }
        });
    }
}
