package star.leetcode.old.cn;

import java.util.Arrays;

class HouseRobberIi{
    //2025-05-31 21:28:08
    //打家劫舍 II
    //编号：[213]
    
    public static void main(String[] args) {
        Solution solution = new HouseRobberIi().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1){
            return nums[0];
        }
        if (nums.length == 2){
            return Math.max(nums[0], nums[1]);
        }
        int[] nums2 = Arrays.copyOfRange(nums, 0, nums.length-1);
        int[] nums1 = Arrays.copyOfRange(nums, 1, nums.length);
        return Math.max(robCore(nums1), robCore(nums2));
    }

    public int robCore(int[] nums){
        if (nums.length == 1){
            return nums[0];
        }
        if (nums.length == 2){
            return Math.max(nums[0], nums[1]);
        }
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i-1], dp[i-2] + nums[i]);
        }
        return dp[nums.length-1];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}