package com.example.prision_management.Visitor;

import com.example.prision_management.EntryRequirement;
import com.example.prision_management.Users.Visitor;
import javafx.scene.control.*;

public class EntryRequirementViewController
{
    @javafx.fxml.FXML
    private TextArea EntryRequirementYourInformationTextArea;
    @javafx.fxml.FXML
    private TextArea EntryRequirementTextArea;

    private EntryRequirement requirement;

    @javafx.fxml.FXML
    public void initialize() {
        Visitor visitor = new Visitor("V001", "1234", "Simum", "01618674695");
        EntryRequirementYourInformationTextArea.setText(
                "Name: " + visitor.getVisitorName() + "\nPhone: " + visitor.getPhoneNumber());
        EntryRequirementYourInformationTextArea.setEditable(false);
        EntryRequirementTextArea.setEditable(false);

        requirement = new EntryRequirement(
                "Valid government photo ID\nApproved visit request ID",
                "Arrive 15 minutes early\nNo phones or bags\nFollow staff instructions");
    }

    @javafx.fxml.FXML
    public void handleEntryRequirementViewRequirementButton() {
        EntryRequirementTextArea.setText(requirement.getRequirements() + "\n\n" + requirement.displayRules());
    }
}