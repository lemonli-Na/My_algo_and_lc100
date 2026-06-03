package Algorithms.LeetCodeHot100.贪心算法;

public class 买卖股票的最佳时机 {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = Integer.MIN_VALUE;
        for (int i = 0; i<prices.length; i++){
            if (prices[i] < minPrice){
                minPrice = prices[i];
            }
            if (prices[i] - minPrice > maxProfit){
                maxProfit = prices[i] - minPrice;
            }
        }
        return maxProfit;
    }
}
