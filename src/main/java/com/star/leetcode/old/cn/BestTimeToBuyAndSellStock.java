package star.leetcode.old.cn;

import java.util.HashMap;
import java.util.Map;

class BestTimeToBuyAndSellStock{
    //2025-05-27 13:28:10
    //买卖股票的最佳时机
    //编号：[121]
    
    public static void main(String[] args) {
        Solution solution = new BestTimeToBuyAndSellStock().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxProfit(int[] prices) {
        // 0 不持有
        // dp[i][0] 第 i 天不持有股票的利润
        // 1 持有
        // dp[i][1] 第 i 天持有股票的利润
        // dp[i+1][0] 第 i+1 天不持有, 两种情况，一种是 i 天不持有, 一种是第 i-1 天持有, i 天卖掉
        // dp[i+1][1] 第 i+1 天持有, 两种情况, 一种是第 i 天就持有, 一种是 i-1 天不持有, i 天买入
        int[][] dp = new int[prices.length][2];
        dp[0][0] = 0;
        dp[0][1] = -prices[0]; // 持有股票，那么就没钱了
        for (int i = 1; i < prices.length; i++){
            dp[i][0] = Math.max(dp[i-1][0], prices[i] + dp[i-1][1]);
            dp[i][1] = Math.max(dp[i-1][1], -prices[i]);
        }
        return dp[prices.length - 1][0];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}