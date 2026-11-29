package com.example.prision_management.Visitor;

import com.example.prision_management.VisitRequest;
import com.example.prision_management.Users.Visitor;
import javafx.scene.control.*;
import java.io.FileWriter;
import java.io.IOException;

import java.time.LocalDate;

public class RequestPrisonerVisitViewController
{
    @javafx.fxml.FXML
    private DatePicker RequestPrisonerVisitSubmitDateDatePicker;
    @javafx.fxml.FXML
    private TextField VisitorNametextField;
    @javafx.fxml.FXML
    private TextField PrisonerIdTextField;
    @javafx.fxml.FXML
    private TextField PhoneNumberTextField;
    @javafx.fxml.FXML
    private TextArea VisitPurposeTextArea;

    private Visitor visitor;

    @javafx.fxml.FXML
    public void initialize() {
        visitor = new Visitor("V001", "1234", "Simum", "01618674695");
        VisitorNametextField.setText(visitor.getVisitorName());
        PhoneNumberTextField.setText(visitor.getPhoneNumber());

    }

    @javafx.fxml.FXML
    public void handleSubmitRequestButton() {
        String prisonerId = PrisonerIdTextField.getText();
        String purpose = VisitPurposeTextArea.getText();
        LocalDate date = RequestPrisonerVisitSubmitDateDatePicker.getValue();

        if (prisonerId.isEmpty()) {
            showAlert( "Please enter the prisoner ID.");
            return;
        }
        if (date == null) {
            showAlert( "Please choose a visit date.");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            showAlert("The date cannot be in the past.");
            return;
        }
        if (purpose.isEmpty()) {
            showAlert( "Please write the purpose of the visit.");
            return;
        }

        String requestId = "VR" + System.currentTimeMillis() % 100000;
        VisitRequest request = new VisitRequest(requestId, prisonerId, purpose, date);

        if (request.submit()) {
            try {
                saveRequestToFile(request);
                PrisonerIdTextField.clear();
                VisitPurposeTextArea.clear();
                RequestPrisonerVisitSubmitDateDatePicker.setValue(null);
            } catch (IOException e) {
                showAlert( "The request could not be saved to the file");
            }
        } else {
            showAlert( "The request could not be submitted.Please check your input");
        }
    }

    private void showAlert( String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void saveRequestToFile(VisitRequest request) throws IOException {
        FileWriter writer = new FileWriter("VisitRequests.txt", true);
        String purpose = request.getPurpose().replace(",", " ").replace("\n", " ");
        writer.write(request.getRequestId() + "," + request.getPrisonerId() + ","
                + purpose + "," + request.getRequestDate() + "," + request.getStatus() + "\n");
        writer.close();
    }
}