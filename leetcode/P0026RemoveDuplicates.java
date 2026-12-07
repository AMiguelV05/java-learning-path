import java.util.Arrays;

public class P0026RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        int i = 1;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i - 1]) {
                nums[i] = nums[j];
                i++;
            }
        }
        return i;
    }

    public static void main(String[] args) {
        P0026RemoveDuplicates removeDuplicates = new P0026RemoveDuplicates();
        int[][] pruebas = {{5}, {2, 2, 2, 2}, {1, 2, 3, 4}, {1, 1, 2, 2, 3, 3}, {-3, -3, -1, 0, 0, 2, 4, 4},
                {1, 1, 1, 2, 3, 3, 4, 5, 5, 6}};
        for (int[] prueba : pruebas) {
            int k = removeDuplicates.removeDuplicates(prueba);
            System.out.println(k + " - " + Arrays.toString(Arrays.copyOf(prueba, k)));
        }
    }
}

/*
 * Tiempo: O(n), Espacio O(1)
 * LeetCode: 1 ms mejor que el 97.51%
 * (En el ejercicio se especifica que el array de nums nunca puede estar vacío)
 * ¿Por qué este algoritmo solo funciona si el arreglo está ordenado?
 * Esto se debe a que el algoritmo detecta duplicados únicamente comparando cada elemento con el inmediato anterior.
 * Si el arreglo no está ordenado, los duplicados pueden aparecer separados y el algoritmo ya no los detecta.
 * ¿Qué daría con [1, 2, 1]?
 * Al final de las iteraciones nos encontraríamos con k = 3 y el arreglo sin modificaciones, el algoritmo busca 2≠1?,
 * luego 1≠2? Ambos son ciertos, por lo que se copian tal cual están y se suma 2 a k.
 */
