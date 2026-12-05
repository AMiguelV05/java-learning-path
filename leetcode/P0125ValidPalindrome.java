public class P0125ValidPalindrome {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        for (int i = 0, j = s.length() - 1; i < j; i++, j--) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    static void main(String[] args) {
        P0125ValidPalindrome p = new P0125ValidPalindrome();
        String[] frases = {"A man, a plan, a canal: Panama", "race a car", " "};
        for (String s : frases) {
            System.out.println(p.isPalindrome(s));
        }
    }
}

/*
 * Tiempo: O(n), Espacio: O(n)
 * LeetCode: 13 ms mejor que el 30.97% (sospecho del uso de los métodos utilizados)
 */
