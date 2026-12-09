import java.util.Arrays;

public class P0283MoveZeroes {
    public void moveZeroesV1(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == 0) {
                    if (nums[j] != 0) {
                        nums[i] = nums[j];
                        nums[j] = 0;
                        break;
                    }
                }
            }
        }
    }

    public void moveZeroesV2(int[] nums) {
        int noCeros = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) nums[noCeros++] = nums[i];
        }
        for (int i = noCeros; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public static void main(String[] args) {
        P0283MoveZeroes solution = new P0283MoveZeroes();

        int[][] pruebas = {{0, 1, 0, 3, 12}, {1, 2, 3, 4, 5}, {0, 0, 0, 0}, {0, 0, 1, 2, 3},
                {1, 0, 2, 0, 3, 0, 4}, {0}, {7}};

        for (int[] prueba : pruebas) {
            System.out.print(Arrays.toString(prueba) + ": ");
            solution.moveZeroesV2(prueba);
            System.out.println(Arrays.toString(prueba));
        }
    }
}

/*
 * LeetCodeV1
 * Tiempo: O(n^2), Espacio: O(1)
 * LeetCode: 57 ms mejor que el 5.06%
 *
 * LeetCodeV2
 * Tiempo: O(n), Espacio O(1)
 * LeetCode: 2 ms mejor que el 97.34%
 * */
