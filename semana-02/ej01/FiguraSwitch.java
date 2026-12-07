package ej01;

public class FiguraSwitch {
    private final TipoFigura tipo;
    private final double radio;
    private final double ancho;
    private final double alto;
    private final double lado1;
    private final double lado2;
    private final double lado3;

    FiguraSwitch(TipoFigura tipo, double radio, double ancho, double alto, double lado1, double lado2, double lado3) {
        this.tipo = tipo;
        this.radio = radio;
        this.ancho = ancho;
        this.alto = alto;
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    TipoFigura getTipo() {
        return tipo;
    }

    public double area() {
        return switch (tipo) {
            case CIRCULO -> Math.PI * radio * radio;
            case RECTANGULO -> ancho * alto;
            case TRIANGULO -> {
                double s = (lado1 + lado2 + lado3) / 2;
                yield Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
            }
        };
    }

    public double perimetro() {
        return switch (tipo) {
            case CIRCULO -> 2 * Math.PI * radio;
            case RECTANGULO -> (ancho + alto) * 2;
            case TRIANGULO -> lado1 + lado2 + lado3;
        };
    }
}
