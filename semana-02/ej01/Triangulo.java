package ej01;

public class Triangulo extends Figura {
    private final double a;
    private final double b;
    private final double c;

    public Triangulo(double a, double b, double c) {
        if (!(a > 0 && b > 0 && c > 0)) throw new IllegalArgumentException("Ningún lado puede ser igual o menor a 0");

        if (a + b <= c || b + c <= a || a + c <= b) throw new IllegalArgumentException("Lados inválidos, " +
                "se debe satisfacer la desigualdad triangular");

        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double perimetro() {
        return a + b + c;
    }
}
