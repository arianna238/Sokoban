module com.example.ubung {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.ubung to javafx.fxml;
    exports com.example.ubung;
}