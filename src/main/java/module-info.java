module com.example.prision_management {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    //requires com.example.prision_management;


    opens com.example.prision_management to javafx.fxml;
    exports com.example.prision_management;

}