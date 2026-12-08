package espoch.edu.ec.calculadorafx.modelo.data;

import espoch.edu.ec.calculadorafx.modelo.access.InterfazOperacion;
import espoch.edu.ec.calculadorafx.modelo.object.Operacion;



public class Operaciones implements InterfazOperacion {

    public float sumar(Operacion operacion) {
        return (operacion.getNumberOne()+ operacion.getNumberTwo());
    }

}
