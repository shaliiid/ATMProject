package org.example.atmproject;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class MainMenuController {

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

public void handleBalance(ActionEvent event) {
    switchScene(event, "BalanceView.fxml");
}

public void handleWithdraw(ActionEvent event) {
    switchScene(event, "WithdrawView.fxml");
}

public void handleDeposit(ActionEvent event) {
    switchScene(event, "DepositView.fxml");
}

public void handleTransfer(ActionEvent event) {
    switchScene(event, "TransferView.fxml");
}

public void handleExit(ActionEvent event) {
    LoginController.currentAccount = null;
    switchScene(event, "LoginView.fxml");
}
}