package star.leetcode.old.cn;

class PalindromicSubstrings{
    //2025-06-03 22:52:33
    //回文子串
    //编号：[647]
    
    public static void main(String[] args) {
        Solution solution = new PalindromicSubstrings().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        // 从 i - j 是否为回文串
        //   a  c  a  b  a  c  d
        // a 1  0  1  0  0
        // c    1  0  0  0
        // a       1  0  1
        // b          1
        // a             1
        // c                1
        // d                   1
        boolean[][] dp = new boolean[s.length()][s.length()];
        for (int i = 0; i < s.length(); i++) {
            dp[i][i] = true;
        }
        // dp[i][j] = dp[i-1][j+1] && nums[i] == nums[j]
        // dp[1][2] = dp[0][3] && nums[1] == nums[2]
        // i < j
        for (int j = 1; j < s.length(); j++) {
            for (int i = 0; i < j; i++) {
                if (s.charAt(i) == s.charAt(j)){
                    if (j - i < 3){
                        dp[i][j] = true;
                    }else {
                        dp[i][j] = dp[i+1][j-1];
                    }
                }
            }
        }

        for (int i = 0; i < s.length(); i++){
            for (int j = 0; j < s.length(); j++) {
                if (dp[i][j]){
                    count++;
                }
            }
        }
        return count;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}