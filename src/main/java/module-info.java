module com.nightr4c3r.parcial2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.nightr4c3r.parcial2 to javafx.fxml;
    exports com.nightr4c3r.parcial2;
}