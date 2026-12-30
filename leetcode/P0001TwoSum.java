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
        return null;
    }

    public static void main(String[] args) {
        P0001TwoSum solution = new P0001TwoSum();
        int[][] nums = {
                {2, 7, 11, 15}, {3, 3}, {1, 5, 3, 7}, {-1, -2, -3, -4, -5}, {-10, 20, 10, -5}, {1, 2, 3},
                {1, 2, 3, 4, 5, 6, 7, 8, 9}, {4, 4, 2}, {-3, 1, 3, 2}, {5}};
        int[] targets = {9, 6, 8, -8, 5, 100, 17, 6, 0, 5};

        for (int i = 0; i < nums.length; i++) {
            int[] result = solution.twoSum(nums[i], targets[i]);
            System.out.println("Caso " + (i + 1) + ":");
            System.out.println("Array: " + Arrays.toString(nums[i]));
            System.out.println("Target: " + targets[i]);
            System.out.println("Resultado: " + Arrays.toString(result));
        }
    }
}

/*
 * Tiempo: O(n), Espacio: O(n)
 * LeetCode: 2 ms mejor que el 99.37%
 */