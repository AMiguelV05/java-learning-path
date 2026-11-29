import java.util.Arrays;
import java.util.Scanner;

public class Ej02Estadisticas {
    public static double min(double[] array) {
        double min = array[0];
        for (double valor : array) {
            if (valor < min){
                min = valor;
            }
        }
        return min;
    }

    public static double max(double[] array) {
        double max = array[0];
        for (double valor : array) {
            if (valor > max){
                max = valor;
            }
        }
        return max;
    }

    public static double promedio(double[] array) {
        double suma = 0;
        for (double valor : array) {
            suma += valor;
        }
        return suma / array.length;
    }

    // Para experimento bajo el capó
    public static void modificar(double[] datos) {
        datos[0] = 999;
    }

    public static void reemplazar(double[] datos) {
        datos = new double[]{1, 2, 3};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el umbral de alerta: ");
        double umbral = sc.nextDouble();

        int indiceUmbral = -1;
        int pasanUmbral = 0;

        System.out.print("¿Cuántas lecturas?: ");
        int nLecturas = sc.nextInt();

        if (nLecturas > 0) {
            double[] lecturas = new double[nLecturas];

            System.out.printf("%nPor cada lectura presiona Enter%n");

            for (int i = 0; i < nLecturas; i++) {
                System.out.printf("Lectura [%d]: ", i + 1);
                lecturas[i] = sc.nextDouble();
            }

            double min = min(lecturas);
            double max = max(lecturas);
            double promedio = promedio(lecturas);

            for (int i = 0; i < nLecturas; i++) {
                double lectura = lecturas[i];

                if (lectura > umbral) {
                    if (indiceUmbral == -1) {
                        indiceUmbral = i;
                    }
                    pasanUmbral++;
                }
            }

            String extra = "Sin lecturas sobre el umbral";
            if (pasanUmbral > 0) {
                extra = String.format("Lecturas sobre el umbral: %d, primera en indice [%d]", pasanUmbral, indiceUmbral);
            }
            System.out.printf("Min: %.2f | Max: %.2f | Prom: %.2f %n%s%n", min, max, promedio, extra);


            // Inicio de experimento bajo el capó
            System.out.println("Antes:   " + Arrays.toString(lecturas));
            modificar(lecturas);
            System.out.println("Después: " + Arrays.toString(lecturas));

            System.out.println("Antes:   " + Arrays.toString(lecturas));
            reemplazar(lecturas);
            System.out.println("Después: " + Arrays.toString(lecturas));
        }
        else{
            System.out.println("Sin lecturas que evaluar");
        }
        sc.close();
    }
}


/*
    ¿Por qué modificar sí cambia el arreglo original?
    Se está accediendo directamente al dato que contiene el Array en la posición 0 y se está modificando.
    ¿Por qué reemplazar no lo cambia?
    Lo que estamos haciendo es asignar una nueva dirección a la variable datos que apunta a un nuevo Array.
    Entonces, ¿Java pasa los parámetros por valor o por referencia?
    En java se pasan los parámetros por valor. Con objetos y arreglos, el valor que se copia es la referencia.

    ¿Cuántas veces se recorre el arreglo en la versión con métodos? (min, max, promedio, umbral…)
    Se recorre cuatro veces el mismo arreglo para llegar al resultado.
    ¿Y en tu primera versión, con un solo ciclo?
    Solo se recorre una vez el arreglo.
    Con 10 millones de lecturas, ¿cuál usarías y por qué?
    Utilizaría mi primera versión, ya que solo se recorrerían los datos una vez y nos ahorraríamos
    recursos en la ejecución (10 millones de lecturas recorridas vs 40 millones de lecturas); la desventaja es
    que es más complicado de probar cada implementación/feature y un poco menos legible.
*/
