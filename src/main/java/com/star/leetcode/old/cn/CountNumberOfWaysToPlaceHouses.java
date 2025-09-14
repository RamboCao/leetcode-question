package star.leetcode.old.cn;

class CountNumberOfWaysToPlaceHouses{
    //2025-06-17 13:20:31
    //统计放置房子的方式数
    //编号：[2320]
    
    public static void main(String[] args) {
        Solution solution = new CountNumberOfWaysToPlaceHouses().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        private static final int MOD = 1_000_000_007;
        private static final int MX = 1_000_1;
        private static int[] dp = new int[MX];
        static{
            dp[0] = 1;
            dp[1] = 2;
            for(int i = 2; i < MX; i++){
                dp[i] = (dp[i-1] + dp[i-2]) % 1000000007;
            }
        }
        public int countHousePlacements(int n) {
            return (int) ((long) dp[n] * dp[n] % MOD);
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}