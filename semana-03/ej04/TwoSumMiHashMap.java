package ej04;

import ej03.MiHashMap;

import java.util.Arrays;

public class TwoSumMiHashMap {

    public static int[] twoSum(int[] nums, int target) {
        MiHashMap<Integer, Integer> map = new MiHashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                return new int[]{map.get(target - nums[i]), i};
            }
            map.put(nums[i], i);
        }
        throw new IllegalArgumentException("No existe solución para el objetivo " + target);
    }

    public static void main(String[] args) {
        int[][] nums = {{2, 7, 11, 15}, {3, 3}, {5, 2}};
        int[] targets = {9, 6, 8};

        for (int i = 0; i < nums.length; i++) {
            try {
                System.out.println("Caso " + (i + 1) + ":");
                System.out.println("Array: " + Arrays.toString(nums[i]));
                System.out.println("Target: " + targets[i]);
                int[] result = twoSum(nums[i], targets[i]);
                System.out.println("Resultado: " + Arrays.toString(result));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

/*
 * ¿Por qué MiHashMap no es un Map?
 * Una clase no es un Map solo por implementar algunos métodos parecidos, como es este caso.
 * Solo es un Map si se declara explícitamente que implementa la interfaz Map.
 */
