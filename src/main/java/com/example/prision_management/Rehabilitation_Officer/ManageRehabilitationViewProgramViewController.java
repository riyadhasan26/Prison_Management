package com.example.prision_management.Rehabilitation_Officer;

import com.example.prision_management.RehabilitationProgram;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ManageRehabilitationViewProgramViewController
{
    @javafx.fxml.FXML
    private TableView<RehabilitationProgram> ManageRehabilitationProgramTableview;
    @javafx.fxml.FXML
    private TableColumn<RehabilitationProgram, String> ManageRehabilitationProgramDescription;
    @javafx.fxml.FXML
    private TextField ManageRehabilitationProgramProgramNameTextField;
    @javafx.fxml.FXML
    private TextField ManageRehabilitationProgramProgramDurationTextField;
    @javafx.fxml.FXML
    private TableColumn<RehabilitationProgram, Integer> ManageRehabilitationProgramDurationCol;
    @javafx.fxml.FXML
    private TextArea ManageRehabilitationProgramProgramTextArea;
    @javafx.fxml.FXML
    private TableColumn<RehabilitationProgram, String> ManageRehabilitationProgramNameCol;

    @javafx.fxml.FXML
    public void initialize() {
        ManageRehabilitationProgramNameCol.setCellValueFactory(new PropertyValueFactory<>("programName"));
        ManageRehabilitationProgramDurationCol.setCellValueFactory(new PropertyValueFactory<>("duration"));
        ManageRehabilitationProgramDescription.setCellValueFactory(new PropertyValueFactory<>("description"));

        loadPrograms();
    }

    @javafx.fxml.FXML
    public void handleManageRehabilitationProgramCreateProgramButton() {
        String name = ManageRehabilitationProgramProgramNameTextField.getText();
        String durationText = ManageRehabilitationProgramProgramDurationTextField.getText();
        String description = ManageRehabilitationProgramProgramTextArea.getText();

        if (name.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "enter the program name");
            return;
        }
        if (durationText.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "enter the program duration");
            return;
        }

        int duration;
        try {
            duration = Integer.parseInt(durationText);
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Duration must be a number of days");
            return;
        }

        if (description.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "enter the program description");
            return;
        }

        RehabilitationProgram program = new RehabilitationProgram(name, description, duration);
        if (!program.createProgram()) {
            showAlert(Alert.AlertType.ERROR, "program could not be created,please check your input");
            return;
        }

        try {
            String cleanName = name.replace(",", " ");
            String cleanDescription = description.replace(",", " ").replace("\n", " ");

            FileWriter writer = new FileWriter("RehabilitationPrograms.txt", true);
            writer.write(cleanName + "," + duration + "," + cleanDescription + "\n");
            writer.close();

            ManageRehabilitationProgramTableview.getItems().add(
                    new RehabilitationProgram(cleanName, cleanDescription, duration));

            ManageRehabilitationProgramProgramNameTextField.clear();
            ManageRehabilitationProgramProgramDurationTextField.clear();
            ManageRehabilitationProgramProgramTextArea.clear();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "The program could not be saved to the file.");
        }
    }

    private void loadPrograms() {
        try {
            Scanner scanner = new Scanner(new File("RehabilitationPrograms.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 3) {
                    ManageRehabilitationProgramTableview.getItems().add(
                            new RehabilitationProgram(parts[0], parts[2], Integer.parseInt(parts[1])));
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}