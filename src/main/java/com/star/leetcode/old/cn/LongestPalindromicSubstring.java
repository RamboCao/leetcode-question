package star.leetcode.old.cn;

import java.util.Arrays;

class LongestPalindromicSubstring {
    //2025-05-23 14:13:49
    //最长回文子串
    //编号：[5]

    public static void main(String[] args) {
        Solution solution = new LongestPalindromicSubstring().new Solution();
        // TO TEST
        // babad
        // dp[i][j] -> s 从 i - j 是否是回文的
        // dp[i][j] -> dp[i+1][j-1] = 1 && s.charAt(i) == s.charAt(j)
        /**   j
         *    0 1 2 3 4
         *    b a b a d
      i  *0 b 1 0
         *1 a   1
         *2 b    1
         *3 a      1
         *4 d        1
         */
        System.out.println(solution.longestPalindrome("ac"));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public String longestPalindrome(String s) {
            int len = s.length();
            if (len <= 1){
                return s;
            }
            int[][] dp = new int[len][len];
            for (int i = 0; i < len; i++) {
                dp[i][i] = 1;
            }

            int start = 0;
            int maxLen = 1;

            for(int j = 1; j < len; j++){
                for(int i = 0; i < j; i++){
                    if (s.charAt(i) == s.charAt(j)){
                        if (j - i < 3){
                            dp[i][j] = 1;
                        }else {
                            dp[i][j] = dp[i+1][j-1];
                        }
                    }else {
                        dp[i][j] = 0;
                    }
                    if (dp[i][j] == 1 && maxLen < j - i + 1){
                        maxLen = j - i + 1;
                        start = i;
                    }
                }
            }
           return s.substring(start, maxLen + start);
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}