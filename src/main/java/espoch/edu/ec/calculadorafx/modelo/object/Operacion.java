package espoch.edu.ec.calculadorafx.modelo.object;

public class Operacion {
    private float numberOne;
    private float numberTwo;

    public Operacion(float numberOne, float numberTwo) {
        this.numberOne = numberOne;
        this.numberTwo = numberTwo;
    }

    public Operacion() {
    }

    public float getNumberOne() {
        return numberOne;
    }

    public void setNumberOne(float numberOne) {
        this.numberOne = numberOne;
    }

    public float getNumberTwo() {
        return numberTwo;
    }

    public void setNumberTwo(float numberTwo) {
        this.numberTwo = numberTwo;
    }
    
    
}
