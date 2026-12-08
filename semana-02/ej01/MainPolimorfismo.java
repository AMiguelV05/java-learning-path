package ej01;

import static java.lang.Double.NaN;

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
 * Si existen 10 métodos que utilizan switch para identificar los tipos de figuras y se agrega una nueva figura,
 * es necesario modificar los 10 métodos para que reconozcan ese nuevo tipo.
 * Si alguien olvida actualizar uno, puede provocar resultados incorrectos o errores.
 * El principio abierto/cerrado establece que una clase debe estar abierta para extenderse, pero cerrada para modificarse.
 * Cuando necesitamos agregar una nueva funcionalidad, lo ideal es poder hacerlo agregando nuevas clases o
 * comportamientos sin tener que modificar el código que ya funciona.
 *
 * Parte A: al agregar el triángulo tuve que modificar varios archivos y lugares del código, incluyendo los métodos
 * area() y perimetro(). 16 Líneas modificadas (nuevas y ya existentes)
 * Parte B (polimorfismo): cada figura tiene su propia clase y se encarga de calcular su área y perímetro.
 * Para agregar otra figura, basta con crear una nueva clase que implemente los métodos de Figura,
 * sin modificar las clases existentes. (No líneas modificadas, solo una nueva clase agregada aprovechando lo que ya existía).
 *
 * */
