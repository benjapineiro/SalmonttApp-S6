package model;

public class plantaProceso extends unidadOperativa{
    private String capacidadProceso;

    public plantaProceso(String nombre, String comuna, String capacidadProceso){
        super(nombre, comuna);
        this.capacidadProceso = capacidadProceso;
    }

    public String getCapacidadProceso(){
        return capacidadProceso;
    }
    public void setCapacidadProceso(String capacidadProceso){
        this.capacidadProceso = capacidadProceso;
    }

    @Override
    public String toString(){
        return "Planta de proceso: " + super.toString() + " Capacidad de Proceso: " + capacidadProceso;
    }
}

