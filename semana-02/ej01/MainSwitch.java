package ej01;

public class MainSwitch {
    public static void main(String[] args) {
        FiguraSwitch circulo = new FiguraSwitch(TipoFigura.CIRCULO, 2, 30, 15, 1, 2, 3);
        FiguraSwitch rectangulo = new FiguraSwitch(TipoFigura.RECTANGULO, 2, 30, 15, 1, 2, 3);
        FiguraSwitch triangulo = new FiguraSwitch(TipoFigura.TRIANGULO, 2, 30, 15, 12, 25, 30);
        FiguraSwitch[] pruebas = {circulo, rectangulo, triangulo};
        for (FiguraSwitch prueba : pruebas) {
            System.out.printf("Area de %s: %.2f | ", prueba.getTipo(), prueba.area());
            System.out.printf("Perimetro de %s: %.2f%n", prueba.getTipo(), prueba.perimetro());
        }
    }
}

/*
* ¿Cuántas líneas se tuvieron que agregar/modificar para añadir la figura del triángulo?
* 16 líneas en tres archivos diferente; 7 lugares distintos, incluyendo modificar cómo se crean las figuras que ya existían
* Debido a como está diseñada la solución, sin importar que figura queremos manejar, siempre tenemos que rellenar
* los demás argumentos del constructor, lo que nos obliga a inventarnos datos innecesarios y aumenta la probabilidad de error al llamarle.
* */
