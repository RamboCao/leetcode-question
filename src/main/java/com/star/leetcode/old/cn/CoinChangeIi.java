package star.leetcode.old.cn;

import java.util.Arrays;

class CoinChangeIi{
    //2025-06-20 16:56:46
    //零钱兑换 II
    //编号：[518]
    
    public static void main(String[] args) {
        Solution solution = new CoinChangeIi().new Solution();
        // TO TEST

    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int change(int amount, int[] coins) {
        int[][] memo = new int[coins.length][amount+1];
        for (int[] x : memo){
            Arrays.fill(x, -1);
        }
        return dfs(amount, coins.length-1, coins, memo);
    }

    private int dfs(int amount, int i, int[] coins, int[][] memo){

        if (i < 0){
            return amount == 0 ? 1 : 0;
        }
        if (memo[i][amount] != -1){
            return memo[i][amount];
        }

        if (amount < coins[i]){
            return memo[i][amount] = dfs(amount, i-1, coins, memo);
        }

        return memo[i][amount] = dfs(amount, i-1, coins, memo) + dfs(amount-coins[i], i, coins, memo);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}