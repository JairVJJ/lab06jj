module com.example.lab06jj {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.example.lab06jj to javafx.fxml;
    exports com.example.lab06jj;
}