package ej01;

public class Rectangulo extends Figura {
    private final double ancho;
    private final double alto;

    Rectangulo(double ancho, double alto) {
        if (!(ancho > 0 || alto > 0)) throw new IllegalArgumentException("Ancho y alto deben ser mayor que cero");
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double area() {
        return ancho * alto;
    }

    @Override
    public double perimetro() {
        return (ancho + alto) * 2;
    }
}
