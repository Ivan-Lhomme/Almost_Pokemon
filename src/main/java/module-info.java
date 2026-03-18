module com {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;


    opens com to javafx.fxml;
    exports com;
    exports com.controllers;
    opens com.controllers to javafx.fxml;
    exports com.status;
    opens com.status to javafx.fxml;
    exports com.models;
    opens com.models to javafx.fxml;
    exports com.lists;
    opens com.lists to javafx.fxml;
}