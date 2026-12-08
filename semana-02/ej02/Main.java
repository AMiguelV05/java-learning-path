package ej02;

public class Main {

    public static void probarBateria(Bateria bateria, int consumo, int carga) {
        System.out.println(bateria);

        bateria.cargar(1000);
        System.out.println(bateria);

        bateria.consumir(consumo);
        System.out.printf("%s ¿Está baja?: %b%n", bateria, bateria.estaBaja());

        bateria.cargar(carga);
        System.out.println(bateria);
    }

    public static void main(String[] args) {

        Bateria bateriaBuena1 = new Bateria(30000000, 30000000);
        Bateria bateriaBuena2 = new Bateria(3500, 2500);

        probarBateria(bateriaBuena1, 30000001, Integer.MAX_VALUE);
        probarBateria(bateriaBuena2, 2500, 1250);

        try {
            bateriaBuena1.cargar(-5);
            System.out.println("No se debe aceptar");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            bateriaBuena1.consumir(-100);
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

/*
 * ¿Por qué el porcentaje no se guarda en un campo?
 * Porque su valor depende directamente de los atributos cargaMah y capacidadMah.
 * Cada vez que se ejecutara cargar() o consumir(), se tendría que actualizar el campo de porcentaje.
 * Esto deriva a la duplicación de información y a la inconsistencia si es que se olvida de actualizar en algún método.
 */
