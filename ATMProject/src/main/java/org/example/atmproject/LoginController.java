package org.example.atmproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField accountField;

    @FXML
    private PasswordField pinField;

    @FXML
    private Label messageLabel;

    private static BankDatabase bankDatabase = new BankDatabase();
    public static Account currentAccount;

    @FXML
    public void handleLogin(ActionEvent event) {

        try {
            int accountNumber = Integer.parseInt(accountField.getText());
            int pin = Integer.parseInt(pinField.getText());

            currentAccount = bankDatabase.authenticateUser(accountNumber, pin);

            if (currentAccount != null) {

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("MainMenuView.fxml")
                );

                Parent root = loader.load();

                Stage stage = (Stage) accountField.getScene().getWindow();
                stage.setScene(new Scene(root));

            } else {
                messageLabel.setText("Invalid account or PIN");
            }

        } catch (Exception e) {
            messageLabel.setText("Enter valid numbers");
        }
    }
}