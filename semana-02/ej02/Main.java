package ej02;

public class Main {
    public static void main(String[] args) {

        Bateria bateriaBuena = new Bateria(30000000, 30000000);
        System.out.println(bateriaBuena);
        bateriaBuena.cargar(1000);
        System.out.println(bateriaBuena);
        bateriaBuena.consumir(30000001);
        System.out.printf("%s ¿Está baja?: %b%n", bateriaBuena, bateriaBuena.estaBaja());
        bateriaBuena.cargar(Integer.MAX_VALUE);
        System.out.println(bateriaBuena);
        try {
            bateriaBuena.cargar(-5);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            bateriaBuena.consumir(-100);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Bateria(0, 2500);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Bateria(3000, 3500);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
