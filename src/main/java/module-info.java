module com.example.universityappointmentsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.prefs;
    requires java.desktop;

    opens com.example.universityappointmentsystem to javafx.fxml;
    exports com.example.universityappointmentsystem;
}