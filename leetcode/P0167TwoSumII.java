import java.util.Arrays;

public class P0167TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = numbers.length - 1;
        while (i < j) {
            if (numbers[i] + numbers[j] == target) break;
            else if (numbers[i] + numbers[j] > target) j--;
            else i++;
        }
        return new int[]{i + 1, j + 1};
    }

    public static void main(String[] args) {
        P0167TwoSumII twoSum = new P0167TwoSumII();
        int[][] nums = {{2, 7, 11, 15}, {2, 3, 4}, {-1, 0}, {1, 2, 3, 4, 5}, {-5, -3, -1, 0, 2, 4},
                {-10, -5, 0, 5, 10}, {1, 2}};
        int[] target = {9, 6, -1, 9, -4, 0, 3};
        for (int i = 0; i < nums.length; i++) {
            System.out.println(Arrays.toString(twoSum.twoSum(nums[i], target[i])));
        }
    }
}

/*
 * Tiempo: O(n), Espacio O(1)
 * LeetCode: 2 ms mejor que el 98.74%
 *
 * Se hace la implementación así, ya que las restricciones del problema evitan el overflow por sí solas.
 * */
