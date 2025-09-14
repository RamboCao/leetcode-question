package star.leetcode.old.cn;

import java.lang.reflect.Array;
import java.util.Arrays;

class LongestIncreasingSubsequence{
    //2025-06-03 21:45:07
    //最长递增子序列
    //编号：[300]
    
    public static void main(String[] args) {
        Solution solution = new LongestIncreasingSubsequence().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {

    public int lengthOfLIS(int[] nums) {
       int[] dp = new int[nums.length];
       int result = 1;
        Arrays.fill(dp, 1);
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]){
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                    result = Math.max(dp[i], result);
                }
            }
        }
        return result;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}