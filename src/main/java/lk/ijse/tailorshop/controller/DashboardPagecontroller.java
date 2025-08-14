package lk.ijse.tailorshop.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.net.URL;


import java.io.IOException;
import java.util.Optional;

public class DashboardPagecontroller {

    public AnchorPane ancMainContainar;

    private void setUi(String fileName) {
        try {
            URL resource = getClass().getResource("/view/" + fileName + ".fxml");

            if (resource == null) {
                System.err.println("FXML file not found: " + fileName);
                return;
            }

            Parent node = FXMLLoader.load(resource);
            ancMainContainar.getChildren().clear();
            ancMainContainar.getChildren().add(node);
            AnchorPane.setTopAnchor(node, 0.0);
            AnchorPane.setBottomAnchor(node, 0.0);
            AnchorPane.setLeftAnchor(node, 0.0);
            AnchorPane.setRightAnchor(node, 0.0);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void btnGoCustomerPageOnAction(ActionEvent actionEvent) {
        setUi("CustomerPage");
    }

    public void btnGoMeasurementPageOnAction(ActionEvent actionEvent) {
        setUi("MesurementsPage");
    }

    public void btnGoEmployeePageOnAction(ActionEvent actionEvent) {
        setUi("EmployeePage");
    }

    public void btnGoOrderPageOnAction(ActionEvent actionEvent) {
        setUi("OrderPage");
    }

    public void btnGoTaskPageOnAction(ActionEvent actionEvent) {
        setUi("TaskPage");
    }

    public void btnGoInventoryPageOnAction(ActionEvent actionEvent) {
        setUi("InventoryPage");
    }

    public void btnGoSupplierPageOnAction(ActionEvent actionEvent) {
        setUi("SupplierPage");
    }

    public void btnGoPaymentPageOnAction(ActionEvent actionEvent) {
        setUi("PaymentPage");
    }

    public void btnGoInventorySupplierPageOnAction(ActionEvent actionEvent) { setUi("InventorySupplierPage");
    }

    public void btnGoLogoutOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to logout?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Logout Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                // Close current stage
                Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
                currentStage.close();

                // Open LoginPage
                Parent root = FXMLLoader.load(getClass().getResource("/view/LoginPage.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Login");
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


}
