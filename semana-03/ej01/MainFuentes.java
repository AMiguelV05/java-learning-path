package ej01;


import java.util.List;

public class MainFuentes {
    public static void main(String[] args) {
        FuenteFija fuenteBuena1 = new FuenteFija(20.5);
        FuenteFija fuenteBuena2 = new FuenteFija(21.0);
        FuenteFija fuenteBuena3 = new FuenteFija(22.3);
        FuenteRota fuenteMala1 = new FuenteRota("Fuente Rota 1");
        FuenteRota fuenteMala2 = new FuenteRota("Fuente Rota 2");

        List<Fuente> listaBuena = List.of(fuenteBuena1, fuenteBuena2, fuenteBuena3);
        List<Fuente> listaMala = List.of(fuenteBuena1, fuenteMala1, fuenteBuena2);
        List<Fuente> listaRota = List.of(fuenteMala1, fuenteMala2);

        System.out.println("Lista buena");
        try {
            List<Double> resultado = Lecturas.leerTodoONada(listaBuena);
            System.out.println(resultado);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Lista con 1 mala");
        try {
            List<Double> resultado = Lecturas.leerTodoONada(listaMala);
            System.out.println(resultado);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("lista con todas mal");
        try {
            List<Double> resultado = Lecturas.leerTodoONada(listaRota);
            System.out.println(resultado);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Lista vacía");
        try {
            List<Double> resultado = Lecturas.leerTodoONada(List.of());
            System.out.println(resultado);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
