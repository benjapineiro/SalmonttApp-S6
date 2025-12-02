package ui;
import data.gestorUnidades;
import java.util.ArrayList;
import model.unidadOperativa;

public class Main {
    public static void main(String[] args) {

        gestorUnidades gestor = new gestorUnidades();

        ArrayList<unidadOperativa> unidades = gestor.gestorU();

        for (unidadOperativa u : unidades){
            System.out.println(u);
        }
    }
}
