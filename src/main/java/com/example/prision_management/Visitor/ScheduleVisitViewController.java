package com.example.prision_management.Visitor;

import com.example.prision_management.VisitSchedule;
import javafx.scene.control.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class ScheduleVisitViewController
{
    @javafx.fxml.FXML
    private DatePicker ScheduleVisitVisitDateDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> VisitTimeComboBox;
    @javafx.fxml.FXML
    private TextField ApprovedPrisonerIDTextField;

    @javafx.fxml.FXML
    public void initialize() {
        VisitTimeComboBox.getItems().addAll("09:00", "10:00", "11:00", "14:00", "15:00");
    }

    @javafx.fxml.FXML
    public void handleScheduleButton() {
        String prisonerId = ApprovedPrisonerIDTextField.getText();
        LocalDate date = ScheduleVisitVisitDateDatePicker.getValue();
        String time = VisitTimeComboBox.getValue();

        if (prisonerId.isEmpty()) {
            showAlert( "enter the prisoner ID");
            return;
        }
        if (date == null) {
            showAlert( "choose a visit date");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            showAlert( "date cannot be past date");
            return;
        }
        if (time == null) {
            showAlert( "choose a visit time");
            return;
        }

        String requestId = findApprovedRequestId(prisonerId);
        if (requestId == null) {
            showAlert( "prisoner has no approved visit request");
            return;
        }

        if (isTimeBooked(date, time)) {
            showAlert( "This time is booked.Please choose another time");
            return;
        }

        String scheduleId = "SC" + System.currentTimeMillis() % 100000;
        VisitSchedule schedule = new VisitSchedule(scheduleId, requestId, date, LocalTime.parse(time));
        if (!schedule.schedule()) {
            showAlert("visit could not be scheduled.please check your input");
            return;
        }

        try {
            FileWriter writer = new FileWriter("VisitSchedules.txt", true);
            writer.write(scheduleId + "," + requestId + "," + date + "," + time + "," + schedule.getStatus() + "\n");
            writer.close();
            ApprovedPrisonerIDTextField.clear();
            ScheduleVisitVisitDateDatePicker.setValue(null);
            VisitTimeComboBox.setValue(null);
        } catch (IOException e) {
            showAlert( "The visit could not be saved to the file");
        }
    }

    private String findApprovedRequestId(String prisonerId) {
        try {
            Scanner scanner = new Scanner(new File("VisitRequests.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 5 && parts[1].equals(prisonerId) && parts[4].equals("APPROVED")) {
                    scanner.close();
                    return parts[0];
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            return null;
        }
        return null;
    }

    private boolean isTimeBooked(LocalDate date, String time) {
        try {
            Scanner scanner = new Scanner(new File("VisitSchedules.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 5 && parts[2].equals(date.toString()) && parts[3].equals(time) && parts[4].equals("SCHEDULED")) {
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

    private void showAlert( String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }
}