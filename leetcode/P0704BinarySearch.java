public class P0704BinarySearch {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        P0704BinarySearch binarySearch = new P0704BinarySearch();

        int[][] pruebas = {{-1, 0, 3, 5, 9, 12}, {-1, 0, 3, 5, 9, 12}, {}, {10}};
        int[] targets = {9, 2, 5, 10};

        for (int i = 0; i < pruebas.length; i++) {
            System.out.println("Indice: " + binarySearch.search(pruebas[i], targets[i]));
        }
    }
}

/*
 * Tiempo: O(log n), Espacio: O(1)
 * LeetCode: 0 ms mejor que el 100%
 * La idea en la implementación de Arrays.binarySearch() es que Java representa los enteros int
 * mediante complemento a dos (32 bits).
 * >>> realiza un desplazamiento sin signo: rellena con ceros a la izquierda y permite calcular el punto medio
 * correctamente incluso si low + high desborda un int positivo.
 * ¿Por qué binary search es O(log n) y por qué el ciclo siempre termina?
 * En cada iteración reduces el espacio de búsqueda a la mitad. Después de una vuelta quedan n/2, luego n/4, etc.
 * El intervalo se hace más pequeño. Nunca se mantiene igual. Por eso no puede haber un ciclo infinito.
 * ¿Cuántas vueltas como máximo para "n" = 10,000, que es el límite de LeetCode?
 * Máximo 14 vueltas. 2^14 = 16,384
 * ¿Por qué mid + 1 y mid - 1, y no left = mid? ¿Qué pasaría con [1, 3] buscando el 3 si pusieras left = mid?
 * Si haces left = mid, no reduces el intervalo cuando mid coincide con left. Eso puede causar un ciclo infinito.
 * "left" y "mid" serían igual a 0 de forma infinita.
 * */
