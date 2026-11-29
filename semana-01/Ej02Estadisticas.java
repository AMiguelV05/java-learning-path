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
            System.out.printf("Min: %.2f | Max: %.2f | Prom: %.2f %n%s", min, max, promedio, extra);
        }
        else{
            System.out.println("Sin lecturas que evaluar");
        }
        sc.close();
    }
}
