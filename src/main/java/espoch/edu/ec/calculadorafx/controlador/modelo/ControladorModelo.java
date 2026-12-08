package espoch.edu.ec.calculadorafx.controlador.modelo;

import espoch.edu.ec.calculadorafx.controlador.interfaz.ControladorInterfaz;
import espoch.edu.ec.calculadorafx.modelo.access.InterfazOperacion;
import espoch.edu.ec.calculadorafx.modelo.data.Operaciones;
import espoch.edu.ec.calculadorafx.modelo.object.Operacion;

public class ControladorModelo {

    public void controlarOperaciones(ControladorInterfaz controladorInterfaz) {

        try {

            float numOne = Float.parseFloat(controladorInterfaz.getNumberOne());
            float numTwo = Float.parseFloat(controladorInterfaz.getNumberTwo());
            
            Operacion operacion = new Operacion(numOne, numTwo);
            InterfazOperacion interfazOperacion = new Operaciones();
            float respuesta = interfazOperacion.sumar(operacion);

            controladorInterfaz.setResultado(String.valueOf(respuesta));

        } catch (Exception e) {
            controladorInterfaz.mostrarError();
        }
    }

}
