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
        throw new IllegalArgumentException("No existe solución para el objetivo " + objetivo);
    }

    public static void main(String[] args) {
        int[][] nums = {{2, 7, 11, 15}, {3, 2, 4}, {3, 3}, {-5, 7, 2}, {1, 2}};
        int[] objetivos = {9, 6, 6, -3, 10};
        for (int i = 0; i < nums.length; i++) {
            System.out.println(Arrays.toString(twoSum(nums[i], objetivos[i])));
        }
    }
}

/* Complejidad de tiempo y espacio de tu solución.
 * Temporal: O(n^2), Espacial: O(1)
 * ¿Qué regresaste para el caso "no hay solución" y por qué?
 * Regresé un valor null, lo que se pide regresar es un arreglo de enteros que al final pasan una dirección,
 * entonces se intercambia la dirección del arreglo por un null cuando no existe una solución
 * (se cambia por una excepción para evitar errores silenciosos sin mensaje claro).
 * ¿Puedes hacerlo mejor?
 * Sí, utilizando HashMap. Por cada iteración que hagamos, obtenemos el número del array y calculamos el complemento
 * para llegar a target, si el complemento ya existe en el hashmap, regresamos el índice del núm. actual y el del complemento.
 * Aclara el problema. ¿Puede haber negativos? ¿El arreglo viene ordenado? ¿Qué regreso si no hay solución? Escribe tus supuestos.
 * Puede haber negativos. No necesariamente viene ordenado. Libre (ya vimos que es mejor un throw a un fallo silencioso).
 * Resuelve un ejemplo a mano. Toma [3, 2, 4] con objetivo 6 y anota qué pares revisas y en qué orden.
 * Pensando en fuerza bruta: tomo 3+2 = 5, no es la respuesta, continuo; 3+4=7 X; 2+4=6, respuesta correcta,
 * creo un array y meto los índices que corresponden a los números de la respuesta.
 * Propón la solución más simple (fuerza bruta), aunque sea lenta.
 * Dos ciclos for, el primero va desde el inicio del Array y el segundo uno más adelante. Se van haciendo las sumas,
 * cuando lleguemos al resultado, guardamos los índices en un nuevo array y los retornamos.
 * ¿Por qué sale [I@1b6d3586 al imprimir un arreglo directo?
 * Imprime la referencia y el hash del arreglo [I = array de tipo int,
 * @1b6d3586 = hash code hexadecimal, es el identity hash code del objeto.
 * LEETCODE:
 * 44 ms vence al 32.10% de las soluciones, 46.9 MB vence al 33.15% de las soluciones
 */
