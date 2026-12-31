package ej01;

public class FuenteRota implements Fuente {
    private String nombre;

    public FuenteRota(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public double leer() {
        throw new IllegalStateException("Error en fuente [" + nombre + "]");
    }
}
