package com.example.prision_management.Rehabilitation_Officer;

import com.example.prision_management.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class RehabilitationOfficerDashboardViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleGenerateRehabilitationReportButton() {

        openScreen("GenerateReportView.fxml");
    }

    @javafx.fxml.FXML
    public void handleTrackRehabilitationProgressButton() {

        openScreen("TrackProgressView.fxml");
    }

    @javafx.fxml.FXML
    public void handleRecordProgramCompletionButton() {

        openScreen("RecordProgramCompletionView.fxml");
    }

    @javafx.fxml.FXML
    public void handleManageRehabilitationProgramsButton() {

        openScreen("ManageRehabilitationProgramView.fxml");
    }

    @javafx.fxml.FXML
    public void handleScheduleVocationalTrainingButton() {

        openScreen("ScheduleVocationalTrainingView.fxml");
    }

    @javafx.fxml.FXML
    public void handleAssignPrisonerToProgramsButton() {

        openScreen("AssignPrisonerView.fxml");
    }

    @javafx.fxml.FXML
    public void handleTrackPrisonerParticipationButton() {

        openScreen("TrackParticipationView.fxml");
    }

    @javafx.fxml.FXML
    public void handleScheduleEducationalTrainingButton() {

        openScreen("ScheduleEducationalTrainingView.fxml");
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