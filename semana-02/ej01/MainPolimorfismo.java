package ej01;

import static java.lang.Float.NaN;

public class MainPolimorfismo {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(2);
        Rectangulo rectangulo = new Rectangulo(15, 3);
        Triangulo triangulo = new Triangulo(3, 4, 5);

        Figura[] figurasCorrectas = {circulo, rectangulo, triangulo};
        for (Figura figura : figurasCorrectas) {
            String nombre = figura.getClass().getSimpleName();
            System.out.printf("%s -> Area: %.2f | Perimetro: %.2f%n", nombre, figura.area(), figura.perimetro());
        }

        try {
            new Circulo(-2);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        try {
            new Rectangulo(-5, 3);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        try {
            new Triangulo(1, 2, 3);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
        try {
            new Triangulo(NaN, 5, 3);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}

/*
 *
 * */
