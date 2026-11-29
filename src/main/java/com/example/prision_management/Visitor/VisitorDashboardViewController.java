package com.example.prision_management.Visitor;

import com.example.prision_management.HelloApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class VisitorDashboardViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleUpdataeVisitorInfoButton() {
        openScreen("UpdateVisitorInfoView.fxml");
    }

    @javafx.fxml.FXML
    public void handleEntryRequirementButton() {
        openScreen("EntryRequirementView.fxml");
    }

    @javafx.fxml.FXML
    public void handleRequestPrisonVisitButton() {
        openScreen("RequestPrisonerVisitView.fxml");
    }

    @javafx.fxml.FXML
    public void handleCheckVisitApprovalButton() {
        openScreen("CheckVisitApprovalView.fxml");
    }

    @javafx.fxml.FXML
    public void handleVisitUpdateButton() {
        openScreen("VisitUpdateView.fxml");
    }

    @javafx.fxml.FXML
    public void handleVisitHistoryButton() {
        openScreen("VisitHistoryView.fxml");
    }

    @javafx.fxml.FXML
    public void handleVisitHourButton() {
        openScreen("VisitHourView.fxml");
    }

    @javafx.fxml.FXML
    public void handleScheduleVisitButton() {
        openScreen("ScheduleVisitView.fxml");
    }

    private void openScreen(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxmlName));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Could not open " + fxmlName);
            alert.showAndWait();
        }
    }
}