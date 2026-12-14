module UnasMagicas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens org.unasmagicas.gestion.app to javafx.fxml;
    opens org.unasmagicas.gestion.controller to javafx.fxml;
    opens org.unasmagicas.gestion.model to javafx.base;

    exports org.unasmagicas.gestion.app;
    exports org.unasmagicas.gestion.controller;
    exports org.unasmagicas.gestion.model;
}