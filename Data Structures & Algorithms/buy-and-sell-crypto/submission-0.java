class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0], maxProfit = 0;
        for (int price : prices) {
            if (price > min) {
                maxProfit = Math.max(maxProfit, price - min);
            } else {
                min = price;
            }
        }
        return maxProfit;
    }
}
