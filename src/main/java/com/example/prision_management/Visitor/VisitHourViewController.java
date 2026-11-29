package com.example.prision_management.Visitor;

import com.example.prision_management.VisitingSlot;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class VisitHourViewController
{
    @javafx.fxml.FXML
    private DatePicker VisitHourVisitDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<VisitingSlot, LocalTime> VisitHourStartTimeCol;
    @javafx.fxml.FXML
    private TableColumn<VisitingSlot, String> VisitHourAvailablityCol;
    @javafx.fxml.FXML
    private TableColumn<VisitingSlot, LocalTime> VisitHourEndTimeCol;
    @javafx.fxml.FXML
    private TableView<VisitingSlot> VisitHoutTableView;

    @javafx.fxml.FXML
    public void initialize() {
        VisitHourStartTimeCol.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        VisitHourEndTimeCol.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        VisitHourAvailablityCol.setCellValueFactory(new PropertyValueFactory<>("availability"));
    }

    @javafx.fxml.FXML
    public void handleVisitHourSearchButton() {
        LocalDate date = VisitHourVisitDateDatePicker.getValue();

        if (date == null) {
            showAlert("Please choose a date");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            showAlert("The date cannot be in the past");
            return;
        }

        VisitHoutTableView.getItems().clear();

        try {
            Scanner scanner = new Scanner(new File("VisitingSlots.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");

                if (parts.length == 5 && parts[1].equals(date.toString())) {
                    VisitingSlot slot = new VisitingSlot(parts[0], date.getDayOfWeek().toString(),
                            LocalTime.parse(parts[2]), LocalTime.parse(parts[3]));
                    slot.setAvailable(!isTimeBooked(date, parts[2]));
                    VisitHoutTableView.getItems().add(slot);
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            showAlert("The visiting hours file was not found");
            return;
        }

        if (VisitHoutTableView.getItems().isEmpty()) {
            showAlert("There is no visiting hours on this date");
        }
    }
    private boolean isTimeBooked(LocalDate date, String time) {
        try {
            Scanner scanner = new Scanner(new File("VisitSchedules.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 5 && parts[2].equals(date.toString())
                        && parts[3].equals(time) && parts[4].equals("SCHEDULED")) {
                    scanner.close();
                    return true;
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            return false;
        }
        return false;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}