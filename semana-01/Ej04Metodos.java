import java.util.Scanner;

public class Ej04Metodos {
    static boolean esPrimo(int n) {
        if (n <= 1) return false;
        for (int i = 2; n / i >= i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static int mcdIterativo(int a, int b) {
        while (b != 0) {
            int tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }

    static int mcdRecursivo(int a, int b) {
        if (b == 0) return a;
        return mcdRecursivo(b, a % b);
    }

    static int factorialInt(int n) {
        if (n < 0) return -1;
        int resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    static long factorialLong(int n) {
        if (n < 0) return -1;
        long resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    static int factorialSeguro(int n) {
        if (n < 0) return -1;
        int resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado = Math.multiplyExact(resultado, i);
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un número: ");
        int n = sc.nextInt();
        System.out.print("Ingresa un segundo número: ");
        int m = sc.nextInt();

        System.out.printf("Es primo: %b%n", esPrimo(n));
        System.out.printf("MCD Iterativo: %d%n", mcdIterativo(n, m));
        System.out.printf("MCD Recursivo: %d%n", mcdRecursivo(n, m));
        System.out.printf("%3s | %-12s | %-20s%n", "n", "int", "long");

        for (int i = 1; i <= 21; i++) {
            System.out.printf("%3d | %-12d | %-20d%n", i, factorialInt(i), factorialLong(i));
        }
        for (int i = 1; i <= 21; i++) {
            System.out.printf("Factorial SEGURO de %d: %d%n", i, factorialSeguro(i));
        }

        sc.close();
    }
}

/*Bajo el capó
* Predicciones de falla para int y long:
* Integer: falla una vez que el factorial de 'n' número es calculado y supera el valor MAX_VALUE de que es 2147483647, 12!
* Long: sucederá exactamente lo mismo, solo que esta vez, el valor llega hasta 9,223,372,036,854,775,807, 20!
* El error lanzado en Java cuando nos encontramos con una recursión demasiado profunda es StackOverflowError.
* El algoritmo de Euclides nunca llega a este error, ya que en cada llamado el problema disminuye
* drásticamente de forma logarítmica.
* ¿Cúando int falla el número siempre es negativo?
* No necesariamente, el fallo del entero es silencioso, cuando se sobrepasa el límite lo que único que hace es que
* da la vuelta, es decir, estando en 2147483647 al sumar 1 regresaremos a -2147483648. Usando la lógica anterior podemos
* deducir que si la suma al número final es mayor a 2147483649, entonces el resultado de la operación será positivo.*/
