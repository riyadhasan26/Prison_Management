package com.example.prision_management.Visitor;

import com.example.prision_management.VisitHistory;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class VisitHistoryViewController
{
    @javafx.fxml.FXML
    private TableColumn<VisitHistory, String> VisitHistoryTableviewPrisonerIdCol;
    @javafx.fxml.FXML
    private TableView<VisitHistory> VisitHistoryTableView;
    @javafx.fxml.FXML
    private TableColumn<VisitHistory, String> VisitHistoryTableViewDateCol;
    @javafx.fxml.FXML
    private TableColumn<VisitHistory, String> VisitHistoryTableViewVisitingHourCol;

    @javafx.fxml.FXML
    public void initialize() {
        VisitHistoryTableviewPrisonerIdCol.setCellValueFactory(new PropertyValueFactory<>("prisonerId"));
        VisitHistoryTableViewDateCol.setCellValueFactory(new PropertyValueFactory<>("visitDate"));
        VisitHistoryTableViewVisitingHourCol.setCellValueFactory(new PropertyValueFactory<>("visitTime"));

        try {
            Scanner scanner = new Scanner(new File("VisitSchedules.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 5) {
                    String prisonerId = findPrisonerId(parts[1]);
                    VisitHistoryTableView.getItems().add(new VisitHistory(prisonerId, parts[2], parts[3]));
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
        }
    }

    private String findPrisonerId(String requestId) {
        try {
            Scanner scanner = new Scanner(new File("VisitRequests.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 5 && parts[0].equals(requestId)) {
                    scanner.close();
                    return parts[1];
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            return "Unknown";
        }
        return "Unknown";
    }
}