package star.leetcode.old.cn;

class MaximalSquare{
    //2025-06-03 11:00:55
    //最大正方形
    //编号：[221]
    
    public static void main(String[] args) {
        Solution solution = new MaximalSquare().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maximalSquare(char[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[][] dp = new int[row+1][col+1];
        // dp[i+1][j+1] 表示以 matrix[i][j] 为右下的最大正方形的边长
        int maxSlide = 0;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                if (matrix[i-1][j-1] == '1'){
                    dp[i][j] = Math.min(Math.min(dp[i-1][j-1], dp[i-1][j]), dp[i][j-1]) + 1;
                    maxSlide = Math.max(dp[i][j], maxSlide);
                }
            }
        }
        return maxSlide * maxSlide;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}