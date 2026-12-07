package ej01;

public class MainPolimorfismo {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(2);
        Rectangulo rectangulo = new Rectangulo(15, 3);
        Figura[] figuras = {circulo, rectangulo};
        for (Figura figura : figuras) {
            String nombre = figura.getClass().getSimpleName();
            System.out.printf("%s -> Area: %.2f | Perimetro: %.2f%n", nombre, figura.area(), figura.perimetro());
        }
    }
}
