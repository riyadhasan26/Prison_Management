package com.example.prision_management.Visitor;

import javafx.scene.control.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CheckVisitApprovalViewController
{
    @javafx.fxml.FXML
    private TextField RequestIdTextField;
    @javafx.fxml.FXML
    private Label StatusLabelView;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleViewStatusButton() {
        String requestId = RequestIdTextField.getText();

        if (requestId.isEmpty()) {
            showAlert("enter a request ID.");
            return;
        }

        boolean found = false;
        try {
            Scanner scanner = new Scanner(new File("VisitRequests.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts[0].equals(requestId)) {
                    StatusLabelView.setText("Status: " + parts[4]);
                    found = true;
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            found = false;
        }

        if (!found) {
            StatusLabelView.setText("");
            showAlert("No request found with this ID.");
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}