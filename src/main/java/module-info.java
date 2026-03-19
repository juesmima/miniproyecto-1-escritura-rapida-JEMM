module com.escriturarapida {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.escriturarapida to javafx.fxml;
    opens com.escriturarapida.controller to javafx.fxml;
    opens com.escriturarapida.model to javafx.fxml;

    exports com.escriturarapida;
    exports com.escriturarapida.controller;
    exports com.escriturarapida.model;
    exports com.escriturarapida.view;
}
