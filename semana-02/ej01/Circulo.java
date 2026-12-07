package ej01;

public class Circulo extends Figura {
    private final double radio;

    Circulo(double radio) {
        if (!(radio > 0)) throw new IllegalArgumentException("El radio debe ser mayor que 0");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * radio;
    }
}
