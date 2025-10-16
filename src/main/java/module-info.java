module com.nightr4c3r.parcial2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens com.nightr4c3r.parcial2 to javafx.fxml;
    exports com.nightr4c3r.parcial2;
}