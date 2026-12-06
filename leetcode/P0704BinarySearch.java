public class P0704BinarySearch {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        P0704BinarySearch binarySearch = new P0704BinarySearch();

        int[][] pruebas = {{-1, 0, 3, 5, 9, 12}, {-1, 0, 3, 5, 9, 12}, {}, {10}};
        int[] targets = {9, 2, 5, 10};

        for (int i = 0; i < pruebas.length; i++) {
            System.out.println("Indice: " + binarySearch.search(pruebas[i], targets[i]));
        }
    }
}

/*
* Tiempo: O(log n), Espacio: O(1)
* LeetCode: 0 ms mejor que el 100%
* */
