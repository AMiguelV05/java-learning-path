import java.util.Arrays;

public class P0977SquaresSortedArray {
    public int[] sortedSquares(int[] nums) {
        int[] sortedArray = new int[nums.length];
        int i = 0, j = nums.length - 1, k = j;

        while (k >= 0) {
            int squaredI = nums[i] * nums[i];
            int squaredJ = nums[j] * nums[j];

            if (squaredI > squaredJ) {
                sortedArray[k] = squaredI;
                i++;
            } else if (squaredI < squaredJ) {
                sortedArray[k] = squaredJ;
                j--;
            } else {
                sortedArray[k] = squaredI;
                i++;
            }
            k--;
        }

        return sortedArray;
    }

    public int[] sortedSquares2(int[] nums) {
        int[] sortedArray = new int[nums.length];
        int izq = 0;
        int der = nums.length - 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            if (Math.abs(nums[izq]) > Math.abs(nums[der])) {
                sortedArray[i] = nums[izq] * nums[izq];
                izq++;
            } else {
                sortedArray[i] = nums[der] * nums[der];
                der--;
            }
        }
        return sortedArray;
    }

    public static void main(String[] args) {
        P0977SquaresSortedArray squared = new P0977SquaresSortedArray();
        int[][] pruebas = {{-4, -1, 0, 3, 10}, {-7, -3, 2, 3, 11}, {0, 1, 2, 3, 4}, {-5, -4, -3, -2, -1},
                {1, 2, 3, 4, 5}, {0}, {-1}, {5}, {-2, 2}, {-3, -1, 1, 3}, {-100, 0, 100}, {-10000, -9999, 9999, 10000}};
        for ( int[] prueba : pruebas) {
            System.out.println(Arrays.toString(squared.sortedSquares(prueba)));
        }
    }
}

/*
* Tiempo: O(n), Espacio: O(n)
* LeetCode: 1 ms mejor que el 100%
* V2 tomada de los ejercicios de LeetCode, decidí agregarla porque se me hizo más limpia la solución.
* */
