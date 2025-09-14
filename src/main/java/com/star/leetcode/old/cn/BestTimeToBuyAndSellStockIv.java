package star.leetcode.old.cn;

class BestTimeToBuyAndSellStockIv{
    //2025-05-27 22:30:17
    //买卖股票的最佳时机 IV
    //编号：[188]
    
    public static void main(String[] args) {
        Solution solution = new BestTimeToBuyAndSellStockIv().new Solution();
        // TO TEST
        int[] prices = new int[]{2,4,1};
        System.out.println(solution.maxProfit(2, prices));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxProfit(int k, int[] prices) {

        // 第 i 天至多 K 次交易后手中 不持有 股票的利润 [][][0]
        // 第 i 天至多 K 次交易后手中 持有 股票的利润 [][][1]

        int[][][] dp = new int[prices.length][k+1][2];
        for (int i = 0; i <= k; i++) {
            dp[0][i][0] = 0;
            dp[0][i][1] = -prices[0];
        }
        for (int i = 1; i < prices.length; i++) {
            for (int j = 1; j <= k; j++) {
                dp[i][j][0] = Math.max(dp[i-1][j][0], dp[i-1][j][1] + prices[i]);
                // 发生一次买的动作，所以 k 要从 k-1 转移过来
                dp[i][j][1] = Math.max(dp[i-1][j][1], dp[i-1][j-1][0] - prices[i]);
            }

        }
        return dp[prices.length-1][k][0];

    }
}
//leetcode submit region end(Prohibit modification and deletion)

}