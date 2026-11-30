import java.util.Arrays;

public class Ej05TwoSum {
    static int[] twoSum(int[] nums, int objetivo) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == objetivo) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    static void main() {
        int[] nums = {3, 3};
        int objetivo = 6;
        System.out.println(Arrays.toString(twoSum(nums, objetivo)));
    }
}

/* Complejidad de tiempo y espacio de tu solución.
 * O(n^2)
 * ¿Qué regresaste para el caso "no hay solución" y por qué?
 * Regresé un valor null, lo que se pide regresar es un arreglo de enteros que al final pasan una dirección,
 * entonces se intercambia la dirección del arreglo por un null cuando no existe una solución.
 * ¿Puedes hacerlo mejor?
 * Sí, utilizando HashMap. Por cada iteración que hagamos, obtenemos el número del array y calculamos el complemento
 * para llegar a target, si el complemento ya existe en el hashmap, regresamos el índice del núm. actual y el del complemento.
 */
