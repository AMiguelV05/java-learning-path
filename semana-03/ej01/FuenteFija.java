package ej01;

public class FuenteFija implements Fuente {
    private final double valor;

    public FuenteFija(double valor) {
        this.valor = valor;
    }

    @Override
    public double leer() {
        return valor;
    }
}
