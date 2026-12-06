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

    public boolean isPalindromeV2(String s) {
        int i = 0, j = s.length() - 1;
        while (i <= j) {
            if (!Character.isLetterOrDigit(s.charAt(i))) {
                i++;
                continue;
            }
            if (!Character.isLetterOrDigit(s.charAt(j))) {
                j--;
                continue;
            }
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        P0125ValidPalindrome p = new P0125ValidPalindrome();
        String[] frases = {"A man, a plan, a canal: Panama", "race a car", " "};
        for (String s : frases) {
            System.out.println("Versión 1: " + p.isPalindrome(s));
            System.out.println("Versión 2: " + p.isPalindromeV2(s));
        }
    }
}

/*
 * Tiempo: O(n), Espacio: O(n)
 * LeetCode: 13 ms mejor que el 30.97% (sospecho del uso de los métodos utilizados)
 * Resultados de la versión 2
 * Tiempo: O(n), Espacio O(1)
 * LeetCode: 3 ms mejor que el 86.60%
 * Diferencias entre implementaciones:
 * La v1 solo conserva caracteres ASCII (a-z y 0-9), mientras que la v2 utiliza Character.isLetterOrDigit(),
 * que también reconoce letras y dígitos Unicode, como 'á'.
 */
