package org.example.atmproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class WithdrawController {

    @FXML
    private Label messageLabel;

    private void withdraw(double amount) {
        Account account = LoginController.currentAccount;

        if (account == null) {
            messageLabel.setText("No account is logged in.");
            return;
        }

        if (account.withdraw(amount)) {
            messageLabel.setText(String.format("Please take your cash: $%.2f", amount));
        } else {
            messageLabel.setText("Insufficient funds.");
        }
    }

    public void withdraw20() {
        withdraw(20);
    }

    public void withdraw40() {
        withdraw(40);
    }

    public void withdraw60() {
        withdraw(60);
    }

    public void withdraw100() {
        withdraw(100);
    }

    public void withdraw200() {
        withdraw(200);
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
        } catch (Exception e) {e.printStackTrace();
        }
    }
}