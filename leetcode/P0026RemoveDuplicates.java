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
            System.out.println(removeDuplicates.removeDuplicates(prueba));
        }
    }
}

/*
 * Tiempo: O(n), Espacio O(1)
 * LeetCode: 1 ms mejor que el 97.51%
 * (En el ejercicio se especifica que el array de nums nunca puede estar vacío)
 */
