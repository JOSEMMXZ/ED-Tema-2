module com.josephsystems.ejerciciosrecursividad {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.ejerciciosrecursividad to javafx.fxml;
    exports com.josephsystems.ejerciciosrecursividad;
}