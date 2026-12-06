public class P0121BestTimeStock {
    public int maxProfit(int[] prices) {
        int maxLocal = 0;
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                if (prices[j] - prices[i] > maxLocal) {
                    maxLocal = prices[j] - prices[i];
                }
            }
            if (maxLocal > maxProfit) {
                maxProfit = maxLocal;
            }
        }
        return maxProfit;
    }

    public int maxProfitV2(int[] prices) {
        int lowestPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < lowestPrice) {
                lowestPrice = price;
            }
            if (maxProfit < price - lowestPrice) {
                maxProfit = price - lowestPrice;
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        P0121BestTimeStock solution = new P0121BestTimeStock();
        int[][] pruebas = {{1, 2, 3, 4, 5}, {5, 4, 3, 2, 1}, {10}, {3, 3, 3, 3}, {}, {7, 1, 5, 3, 6, 4}, {7, 6, 4, 3, 1}};
        for (int[] pr : pruebas) {
            System.out.println("Versión 1: " + solution.maxProfit(pr));
            System.out.println("Versión 2: " + solution.maxProfitV2(pr));
        }
    }
}

/*
 * Tiempo: O(n^2), Espacio: O(1)
 * LeetCode: Time Limit Exceeded
 * Resultados de la versión 2
 * Tiempo: O(n), Espacio O(1)
 * LeetCode: 1 ms mejor que el 99.95%
 * Invariante de lowestPrice:
 * lowestPrice siempre guarda el precio mínimo encontrado hasta el día actual;
 * actualizarlo antes de calcular la ganancia es seguro porque, si hay un nuevo mínimo, la diferencia será 0.
 * */
