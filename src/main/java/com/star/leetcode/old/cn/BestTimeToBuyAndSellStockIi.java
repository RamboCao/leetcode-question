package star.leetcode.old.cn;

class BestTimeToBuyAndSellStockIi{
    //2025-05-27 21:21:16
    //买卖股票的最佳时机 II
    //编号：[122]
    
    public static void main(String[] args) {
        Solution solution = new BestTimeToBuyAndSellStockIi().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxProfit(int[] prices) {
        // 同样定义 dp[i][0] 第 i 天不持有股票
        // 定义 dp[i][1] 第 i 天持有股票
        // 第 i+1 天不持有股票 = 第 i 天不持有股票的利润 || 第 i 天持有股票的利润 + i+1 天卖出股票的利润
        // dp[i+1][0] = max(dp[i][0], dp[i][1] + price[i+1])
        // 第 i+1 天持有股票 = 第 i 天持有股票利润 || i 天不持有股票的利润  - i+1 天买入股票
        // dp[i+1][1] = max(d[[i+1][1], dp[i][0] - price[i+1])
        int[][] dp = new int[prices.length][2];
        dp[0][0]= 0;
        dp[0][1] = -prices[0];
        for (int i = 1; i < prices.length; i++) {
            dp[i][0] = Math.max(dp[i-1][0], dp[i-1][1] + prices[i]);
            // 和只买一次的区别在这里，只买一次那么我 i-1 天不持有股票的利润为 0
            dp[i][1] = Math.max(dp[i-1][1], dp[i-1][0] - prices[i]);
        }
        return dp[prices.length-1][0];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}