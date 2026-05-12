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

public class TransferController {

    @FXML
    private TextField targetAccountField;

    @FXML
    private TextField amountField;

    @FXML
    private Label messageLabel;

    private BankDatabase bankDatabase = new BankDatabase();

    public void handleTransfer() {
        try {
            int targetAccountNumber = Integer.parseInt(targetAccountField.getText());
            double amount = Double.parseDouble(amountField.getText());

            Account currentAccount = LoginController.currentAccount;
            Account targetAccount = bankDatabase.getAccount(targetAccountNumber);

            if (currentAccount == null) { messageLabel.setText("No account is logged in.");
            } else if (targetAccount == null) {
                messageLabel.setText("Target account not found.");
            } else if (currentAccount.getAccountNumber() == targetAccount.getAccountNumber()) {
                messageLabel.setText("Cannot transfer to the same account.");
            } else if (amount <= 0) {
                messageLabel.setText("Transfer must be greater than 0.");
            } else if (currentAccount.withdraw(amount)) {
                targetAccount.deposit(amount);
                messageLabel.setText(String.format("Transfer successful: $%.2f", amount));
                targetAccountField.clear();
                amountField.clear();
            } else {
                messageLabel.setText("Insufficient funds.");
            }

        } catch (NumberFormatException e) {
            messageLabel.setText("Enter valid numbers.");
        }
    }

    public void handleBack(ActionEvent event) {
        switchScene(event, "MainMenuView.fxml");
    }

    private void switchScene(ActionEvent event, String fxmlFile) {
        try { FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 500, 400));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}