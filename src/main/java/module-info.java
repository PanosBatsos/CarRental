module com.example.carrental {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires static lombok;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.carrental to javafx.fxml;
    exports com.example.carrental;

    opens com.example.carrental.controller to javafx.fxml;
    opens com.example.carrental.model to javafx.base;
}