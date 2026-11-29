module com.example.prision_management {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    //requires com.example.prision_management;


    opens com.example.prision_management to javafx.fxml;
    exports com.example.prision_management;
    exports com.example.prision_management.Visitor;
    opens com.example.prision_management.Visitor to javafx.fxml;
    exports com.example.prision_management.Users;
    opens com.example.prision_management.Users to javafx.fxml;
    exports com.example.prision_management.Rehabilitation_Officer;
    opens com.example.prision_management.Rehabilitation_Officer to javafx.fxml;
}