package ej01;

import java.util.ArrayList;
import java.util.List;

public class Lecturas {
    public static List<Double> leerTodoONada(List<Fuente> fuentes){
        List<Double> lista = new ArrayList<>();
        for (Fuente fuente : fuentes) {
            lista.add(fuente.leer());
        }
        return lista;
    }
}
