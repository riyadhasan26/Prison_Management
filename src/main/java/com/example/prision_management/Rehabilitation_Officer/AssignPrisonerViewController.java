package com.example.prision_management.Rehabilitation_Officer;

import com.example.prision_management.ProgramAssignment;
import javafx.scene.control.*;

import java.time.LocalDate;


public class AssignPrisonerViewController
{
    @javafx.fxml.FXML
    private TableColumn<ProgramAssignment, String> AssignPrisonerPrisonerNameCol;
    @javafx.fxml.FXML
    private TableColumn<ProgramAssignment, LocalDate> AssignPrisonerProgramDateCol;
    @javafx.fxml.FXML
    private TableColumn<ProgramAssignment, String> AssignPrisonerProgramNameCol;
    @javafx.fxml.FXML
    private TextField AssignPrisonerPrisonerNameTextField;
    @javafx.fxml.FXML
    private TextField AssignPrisonerSearchPrisonerIdTextField;
    @javafx.fxml.FXML
    private TableView<ProgramAssignment> AssignPrisonerTableView;
    @javafx.fxml.FXML
    private TableColumn<ProgramAssignment, String> AssignPrisonerPrisonerIdCol;
    @javafx.fxml.FXML
    private TextField AssignPrisonerPrisonerIdTextField;
    @javafx.fxml.FXML
    private TextField AssignPrisonerProgramNameTextField;

    @javafx.fxml.FXML
    public void initialize() {

    }

    @javafx.fxml.FXML
    public void handleAssignPrisonerSearchAndLoadTableButton() {
    }
}