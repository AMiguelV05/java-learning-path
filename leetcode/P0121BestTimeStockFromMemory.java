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
        P0121BestTimeStock test = new P0121BestTimeStock();
        int[][] pruebas = {{1, 2, 3, 4, 5}, {10}, {3, 3, 3, 3}, {}, {7, 2, 5, 3, 3, 4}};
        for (int[] pr : pruebas) {
            System.out.println("Versión 1: " + test.maxProfit(pr));
            System.out.println("Versión 2: " + test.maxProfitV2(pr));
        }
    }
}
