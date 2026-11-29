package com.example.prision_management.Visitor;

import com.example.prision_management.VisitNotification;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class VisitUpdateViewController {

    @javafx.fxml.FXML
    private TableColumn<VisitNotification, String> VisitUpdateRequestIdCol;
    @javafx.fxml.FXML
    private TableView<VisitNotification> VisitUpdateTableview;
    @javafx.fxml.FXML
    private TableColumn<VisitNotification, String> VisitUpdateStatusCol;

    @javafx.fxml.FXML
    public void initialize() {
        VisitUpdateRequestIdCol.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        VisitUpdateStatusCol.setCellValueFactory(new PropertyValueFactory<>("type"));

        try {
            Scanner scanner = new Scanner(new File("VisitRequests.txt"));
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 5) {
                    VisitUpdateTableview.getItems().add(new VisitNotification(parts[0], parts[4]));
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
        }
    }
}