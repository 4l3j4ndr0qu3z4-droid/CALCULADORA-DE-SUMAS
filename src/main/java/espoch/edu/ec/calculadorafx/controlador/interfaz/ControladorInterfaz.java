package espoch.edu.ec.calculadorafx.controlador.interfaz;

import espoch.edu.ec.calculadorafx.controlador.modelo.ControladorModelo;
import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.TextFormatter;

public class ControladorInterfaz implements Initializable {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private TextField txtResultado;

    @FXML
    private Button btnSumar;

    @FXML
    private Button btnLimpiar;

    private ControladorModelo controladorModelo = new ControladorModelo();

    public String getNumberOne() {
        return this.txtNumero1.getText();
    }

    public String getNumberTwo() {
        return this.txtNumero2.getText();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.controladorModelo = new ControladorModelo();
    }

    @FXML
    private void onSumar() {
        this.controladorModelo.controlarOperaciones(this);


    }

    @FXML
    private void onLimpiar() {
        txtNumero1.clear();
        txtNumero2.clear();
        txtResultado.clear();

    }

    public void setResultado(String respuesta) {
        txtResultado.setText(respuesta);
    }

    public void mostrarError() {
        this.txtResultado.setText("Error");
    }

}
