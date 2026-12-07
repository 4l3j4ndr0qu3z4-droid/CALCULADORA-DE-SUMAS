package espoch.edu.ec.calculadorafx.controlador.interfaz;

import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Pattern;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

/**
 * Controlador de la interfaz de InterfazPrincipal.fxml.
 * Solo maneja la parte visual: lectura/validacion de los campos,
 * mostrar el resultado y limpiar. La logica de la suma va en el modelo.
 *
 * @author aleja
 */
public class InterfazPrincipalController implements Initializable {

    private static final String CLASE_ERROR = "campo-error";

    /** Acepta signo opcional, digitos y un solo separador decimal (. o ,). */
    private static final Pattern PATRON_NUMERO = Pattern.compile("-?\\d*([.,]\\d*)?");

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private TextField txtResultado;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurarCampoNumerico(txtNumero1);
        configurarCampoNumerico(txtNumero2);

        // Enter en el primer campo pasa al segundo; Enter en el segundo suma
        txtNumero1.setOnAction(e -> txtNumero2.requestFocus());
        txtNumero2.setOnAction(e -> onSumar());

        // El resultado es solo de lectura
        txtResultado.setEditable(false);
        txtResultado.setFocusTraversable(false);

        // Sin esto el foco inicial queda en el boton "Sumar"
        Platform.runLater(() -> txtNumero1.requestFocus());
    }

    @FXML
    private void onSumar() {
        Double numero1 = leerNumero(txtNumero1);
        Double numero2 = leerNumero(txtNumero2);

        if (numero1 == null || numero2 == null) {
            txtResultado.clear();
            // Foco en el primer campo con error
            (numero1 == null ? txtNumero1 : txtNumero2).requestFocus();
            return;
        }

        // TODO: llamar al modelo con numero1 y numero2 y mostrar lo que devuelva:
        // mostrarResultado(modelo.sumar(numero1, numero2));
    }

    @FXML
    private void onLimpiar() {
        txtNumero1.clear();
        txtNumero2.clear();
        txtResultado.clear();
        txtNumero1.getStyleClass().remove(CLASE_ERROR);
        txtNumero2.getStyleClass().remove(CLASE_ERROR);
        txtNumero1.requestFocus();
    }

    /** Escribe el resultado en pantalla sin ceros de sobra (5.0 -> 5). */
    private void mostrarResultado(double valor) {
        txtResultado.setText(BigDecimal.valueOf(valor).stripTrailingZeros().toPlainString());
    }

    /**
     * Lee el campo como numero. Si esta vacio o es invalido lo marca en rojo
     * y devuelve null.
     */
    private Double leerNumero(TextField campo) {
        campo.getStyleClass().remove(CLASE_ERROR);
        try {
            return Double.valueOf(campo.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            campo.getStyleClass().add(CLASE_ERROR);
            return null;
        }
    }

    /** Solo deja escribir numeros y quita la marca de error al volver a escribir. */
    private void configurarCampoNumerico(TextField campo) {
        campo.setTextFormatter(new TextFormatter<String>(cambio
                -> PATRON_NUMERO.matcher(cambio.getControlNewText()).matches() ? cambio : null));
        campo.textProperty().addListener((obs, anterior, nuevo)
                -> campo.getStyleClass().remove(CLASE_ERROR));
    }
}
