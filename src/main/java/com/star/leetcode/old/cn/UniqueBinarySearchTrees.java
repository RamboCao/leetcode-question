package star.leetcode.old.cn;

class UniqueBinarySearchTrees{
    //2025-05-28 17:03:40
    //不同的二叉搜索树
    //编号：[96]
    
    public static void main(String[] args) {
        Solution solution = new UniqueBinarySearchTrees().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int numTrees(int n) {
        // dp[i] : 以 i 为分割点的二叉有序树的个数 = f[0, i-1] * f[i+1, n]
        // 然后将每一个 i 得到的结果进行累加
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        for(int i = 2; i <= n; i++){
            for(int j = 1; j <= i; j++ ){
                dp[i] += dp[j-1] * dp[i-j];
            }

        }
        return dp[n];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}