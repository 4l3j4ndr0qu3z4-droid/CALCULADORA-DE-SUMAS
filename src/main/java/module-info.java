module espoch.edu.ec.calculadorafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens espoch.edu.ec.calculadorafx.controlador.interfaz to javafx.fxml;
    // Carpetas de recursos abiertas para que el FXML pueda leer el .css y los .fxml
    opens fxml;
    opens styles;

    exports espoch.edu.ec.calculadorafx.controlador.interfaz;
    exports espoch.edu.ec.calculadorafx;
}
