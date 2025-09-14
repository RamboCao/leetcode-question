package star.leetcode.old.cn;

class UniquePaths{
    //2025-05-25 16:40:50
    //不同路径
    //编号：[62]
    
    public static void main(String[] args) {
        Solution solution = new UniquePaths().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[n][m];
        for (int i = 0; i < n; i++){
            dp[i][0] = 1;
        }
        for (int j = 0; j < m; j++){
            dp[0][j] = 1;
        }
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        return dp[n-1][m-1];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}