import java.util.Arrays;
import java.util.HashMap;

public class P0001TwoSum {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                return new int[]{map.get(target - nums[i]), i};
            }
            map.put(nums[i], i);
        }
        throw new IllegalArgumentException("No existe solución para el objetivo " + target);
    }

    public static void main(String[] args) {
        P0001TwoSum solution = new P0001TwoSum();
        int[][] nums = {
                {2, 7, 11, 15}, {3, 3}, {1, 5, 3, 7}, {-1, -2, -3, -4, -5}, {-10, 20, 10, -5}, {1, 2, 3},
                {1, 2, 3, 4, 5, 6, 7, 8, 9}, {4, 4, 2}, {-3, 1, 3, 2}, {5}, {3, 2, 4}};
        int[] targets = {9, 6, 8, -8, 5, 100, 17, 6, 0, 5, 6};

        for (int i = 0; i < nums.length; i++) {
            try {
                System.out.println("Caso " + (i + 1) + ":");
                int[] result = solution.twoSum(nums[i], targets[i]);
                System.out.println("Array: " + Arrays.toString(nums[i]));
                System.out.println("Target: " + targets[i]);
                System.out.println("Resultado: " + Arrays.toString(result));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

/*
 * Tiempo: O(n), Espacio: O(n)
 * LeetCode: 2 ms mejor que el 99.37%
 *
 * ¿Qué ganaste y qué pagaste frente a la versión O(n^2)?
 * Redujimos la complejidad temporal drásticamente de O(n^2) a O(n),
 * aceptando que tuvimos que pasar de O(1) a O(n) en cuanto a complejidad espacial.
 * ¿Por qué importa buscar antes de guardar?
 * Para evitar una posible solución usando el mismo elemento dos veces
 */