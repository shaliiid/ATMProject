package org.example.atmproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DepositController {

    @FXML
    private TextField amountField;

    @FXML
    private Label messageLabel;

    public void handleDeposit() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            Account account = LoginController.currentAccount;

            if (account == null) {
                messageLabel.setText("No account is logged in.");
            } else if (amount <= 0) {
                messageLabel.setText("Deposit must be greater than 0.");
            } else {
                account.deposit(amount);
                messageLabel.setText(String.format("Deposit successful: $%.2f", amount));
                amountField.clear();
            }

        } catch (NumberFormatException e) {
            messageLabel.setText("Enter a valid amount.");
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