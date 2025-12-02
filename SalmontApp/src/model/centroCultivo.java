package model;

public class centroCultivo extends unidadOperativa {
    private double toneladasProduccion;

    public centroCultivo(String nombre, String comuna, double toneladasProduccion) {
        super(nombre, comuna);
        this.toneladasProduccion = toneladasProduccion;
    }

    public double getToneladasProduccion() {
        return toneladasProduccion;
    }

    public void setToneladasProduccion(double toneladasProduccion) {
        this.toneladasProduccion = toneladasProduccion;
    }

    public String toString(){
        return "Centro de cultivo: " + super.toString() + ", Produccion: " + toneladasProduccion;
    }
}