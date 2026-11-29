package com.example.prision_management.Visitor;

import com.example.prision_management.Users.Visitor;
import javafx.scene.control.*;

public class UpdateVisitorInfoViewController
{
    @javafx.fxml.FXML
    private TextField UpdateVisitorInfoNamrTextField;
    @javafx.fxml.FXML
    private TextField UpdateVisitorInfoPhoneTextField;

    private Visitor visitor;

    @javafx.fxml.FXML
    public void initialize() {
        visitor = new Visitor("V001" , "1234", "Simum", "01618674695");
        UpdateVisitorInfoNamrTextField.setText(visitor.getVisitorName());
        UpdateVisitorInfoPhoneTextField.setText(visitor.getPhoneNumber());
    }

    @javafx.fxml.FXML
    public void handleUpdateVisitorInfoSaveChangeButton() {
        String name = UpdateVisitorInfoNamrTextField.getText();
        String phone = UpdateVisitorInfoPhoneTextField.getText();

        if (name.isEmpty() || phone.isEmpty()) {
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Name or phone Number cant be empty");
            a.showAndWait();
            return;
        }

        visitor.updateVisitorInformation(name, phone);

    }

}