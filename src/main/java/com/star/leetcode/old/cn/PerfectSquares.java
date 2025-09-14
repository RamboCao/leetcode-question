package star.leetcode.old.cn;

import java.util.Arrays;

class PerfectSquares{
    //2025-06-03 16:17:11
    //完全平方数
    //编号：[279]
    
    public static void main(String[] args) {
        Solution solution = new PerfectSquares().new Solution();
        // TO TEST
        System.out.println(solution.numSquares(12));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {

    private static final int[][] memo= new int[101][10001];

    static{
        for(int[] row : memo){
            Arrays.fill(row, -1);
        }
    }

    public static int numSquares(int n) {
        if (n == 1){
            return 1;
        }
        return dfs((int) Math.sqrt(n), n, memo);

    }

    private static int dfs(int i, int n, int[][] memo){
        if(i == 0){
            return n == 0 ? 0 : Integer.MAX_VALUE;
        }

        if (memo[i][n] != -1){
            return memo[i][n];
        }
        if (i * i > n){
            return memo[i][n] = dfs(i-1, n, memo);
        }
        return memo[i][n] = Math.min(dfs(i-1, n, memo), dfs(i, n - i * i, memo) + 1);
    }






}
//leetcode submit region end(Prohibit modification and deletion)

}