import java.util.Arrays;

public class P0344ReverseString {
    public void reverseString(char[] s) {
        for (int i = 0; i < s.length / 2; i++) {
            char temp = s[i];
            s[i] = s[s.length - 1 - i];
            s[s.length - 1 - i] = temp;
        }
    }

    public static void main(String[] args) {
        P0344ReverseString sol = new P0344ReverseString();
        char[][] chars = {{'h', 'e', 'l', 'l', 'o'}, {'H', 'a', 'n', 'n', 'a'}, {'a', 'b'}, {'a'}, {' '}};
        for (char[] arr : chars) {
            sol.reverseString(arr);
            System.out.println(Arrays.toString(arr));
        }
    }
}

/*
 * Tiempo: O(n), Espacio: O(1)
 * LeetCode: 1 ms mejor que el 83.91%
 */
