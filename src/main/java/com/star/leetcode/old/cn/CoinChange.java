package star.leetcode.old.cn;

import java.util.Arrays;

class CoinChange{
    //2025-06-03 22:20:17
    //零钱兑换
    //编号：[322]
    
    public static void main(String[] args) {
        Solution solution = new CoinChange().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int coinChange(int[] coins, int amount) {
        int ans = dfs(coins, coins.length - 1, amount);
        return ans < Integer.MAX_VALUE / 2 ? ans : -1;
    }

    private int dfs(int[] coins, int i, int target){
        if (i < 0){
            return target == 0 ? 0 : Integer.MAX_VALUE/2;
        }
        if(coins[i] > target){
            return dfs(coins, i-1, target);
        }
        return Math.min(dfs(coins, i-1, target), dfs(coins, i, target-coins[i]) + 1);
    }

}
//leetcode submit region end(Prohibit modification and deletion)

}