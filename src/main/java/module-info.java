module com.madesystems.introduccionalaanimacionporcomputadora {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.madesystems.introduccionalaanimacionporcomputadora to javafx.fxml;
    opens com.madesystems.introduccionalaanimacionporcomputadora.controller to javafx.fxml;

    exports com.madesystems.introduccionalaanimacionporcomputadora;
}