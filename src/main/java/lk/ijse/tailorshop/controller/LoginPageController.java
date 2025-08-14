package lk.ijse.tailorshop.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Node;

import java.io.IOException;

public class LoginPageController {

    @FXML
    private AnchorPane login;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Button cancelButton;

    @FXML
    private Label errorMessageLabel;

    @FXML
    public void initialize() {
        errorMessageLabel.setText("");
    }

    @FXML
    private void handleLoginonAction(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if ("admin".equals(username) && "1234".equals(password)) {
            errorMessageLabel.setText("");

            try {
                Parent root = FXMLLoader.load(getClass().getResource("/view/DashboardPage.fxml"));
                Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Tailor Shop - Menu");
                stage.centerOnScreen();
                stage.show();
            } catch (IOException e) {
                new Alert(Alert.AlertType.ERROR, "Failed to load Menu Page.").show();
                e.printStackTrace();
            }
        } else {
            errorMessageLabel.setText("Invalid Login. Please try again.");
            usernameField.clear();
            passwordField.clear();
        }
    }

    @FXML
    private void handleCancelButtononAction(ActionEvent event) {
        usernameField.clear();
        passwordField.clear();
        errorMessageLabel.setText("");

        // Optional: close app
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
