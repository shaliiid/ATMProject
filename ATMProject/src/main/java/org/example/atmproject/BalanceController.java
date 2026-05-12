package org.example.atmproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class BalanceController {

    @FXML
    private Label balanceLabel;

    @FXML
    public void initialize() {
        Account account = LoginController.currentAccount;

        if (account != null) {
            balanceLabel.setText(String.format("Current Balance: $%.2f", account.getBalance()));
        } else {
            balanceLabel.setText("No account is currently logged in.");
        }
    }
    public void handleBack(ActionEvent event) {
        switchScene(event, "MainMenuView.fxml");
    }

    private void switchScene(ActionEvent event, String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 500, 400));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}