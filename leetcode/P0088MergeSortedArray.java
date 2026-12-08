import java.util.Arrays;

public class P0088MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] >= nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }

    public static void main(String[] args) {
        P0088MergeSortedArray solution = new P0088MergeSortedArray();
        int[][] nums1 = {{1, 3, 5, 0, 0, 0}, {1, 2, 4, 5, 6, 0}, {4, 0, 0, 0, 0, 0}, {4, 5, 6, 0, 0, 0}, {1, 2, 3, 0, 0, 0}, {1}, {0}};
        int[][] nums2 = {{2, 4, 6}, {3}, {1, 2, 3, 5, 6}, {1, 2, 3}, {2, 5, 6}, {}, {1}};
        int[][] mN = {{3, 3}, {5, 1}, {1, 5}, {3, 3}, {3, 3}, {1, 0}, {0, 1}};
        for (int i = 0; i < nums1.length; i++) {
            System.out.print(Arrays.toString(nums1[i]));

            solution.merge(nums1[i], mN[i][0], nums2[i], mN[i][1]);

            System.out.println(Arrays.toString(nums2[i]) +
                    "    ->    " + Arrays.toString(nums1[i]));
        }
    }
}
/*
 * Tiempo: O(m + n), Espacio O(1)
 * LeetCode: 0 ms mejor que el 100%
 */
