public class P0121BestTimeStockFromMemory {
    public int maxProfit(int[] prices) {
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
        P0121BestTimeStockFromMemory test = new P0121BestTimeStockFromMemory();
        int[][] pruebas = {{1, 2, 3, 4, 5}, {10}, {3, 3, 3, 3}, {}, {7, 2, 5, 3, 3, 4}};
        for (int[] pr : pruebas) {
            System.out.println(test.maxProfit(pr));
        }
    }
}
