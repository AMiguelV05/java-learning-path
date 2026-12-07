package ej01;

import static java.lang.Float.NaN;

public class MainPolimorfismo {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(2);
        Rectangulo rectangulo = new Rectangulo(15, 3);
        Rectangulo rectanguloError = new Rectangulo(-5, 3);
        Triangulo triangulo1 = new Triangulo(0, 5, 5);
        Triangulo triangulo2 = new Triangulo(NaN, 3, 4);
        Triangulo triangulo3 = new Triangulo(1, 2, 3);

        Figura[] figuras = {circulo, rectangulo, rectanguloError, triangulo1, triangulo2, triangulo3};
        for (Figura figura : figuras) {
            String nombre = figura.getClass().getSimpleName();
            System.out.printf("%s -> Area: %.2f | Perimetro: %.2f%n", nombre, figura.area(), figura.perimetro());
        }
    }
}
