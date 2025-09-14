package star.leetcode.old.cn;

class BestTimeToBuyAndSellStockIii{
    //2025-05-27 22:15:01
    //买卖股票的最佳时机 III
    //编号：[123]
    
    public static void main(String[] args) {
        Solution solution = new BestTimeToBuyAndSellStockIii().new Solution();
        // TO TEST
        int[] prices = new int[]{3,3,5,0,0,3,1,4};
        System.out.println(solution.maxProfit(prices));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxProfit(int[] prices) {
        int[][][] dp = new int[prices.length][3][2];

//        dp[0][1][0] = 0;
//        dp[0][1][1] = -prices[0];
//        dp[0][2][0] = 0;
//        dp[0][2][1] = -prices[0];

        for (int i = 0; i < 2; i++){
            dp[0][i][0] = 0;
            dp[0][i][1] = -prices[0];
        }
        // dp[i][k][0] 第 i 天的第 k 次交易后不持有
        // dp[i][k][1] 第 i 天的第 k 次交易后持有

        for (int i = 1; i < prices.length; i++){
            for (int k = 1; k <= 2; k++){
                dp[i][k][0] = Math.max(dp[i-1][k][0], dp[i-1][k][1] + prices[i]);
                dp[i][k][1] = Math.max(dp[i-1][k][1], dp[i-1][k-1][0] - prices[i]);
            }
        }
        return dp[prices.length - 1][2][0];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}