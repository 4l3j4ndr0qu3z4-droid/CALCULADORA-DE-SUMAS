package espoch.edu.ec.calculadorafx.controlador.interfaz;

import espoch.edu.ec.calculadorafx.controlador.modelo.ControladorModelo;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

public class ControladorInterfaz implements Initializable {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private TextField txtResultado;

    private ControladorModelo controladorModelo = new ControladorModelo();

    public String getNumberOne() {
        return this.txtNumero1.getText();
    }

    public String getNumberTwo() {
        return this.txtNumero2.getText();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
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
