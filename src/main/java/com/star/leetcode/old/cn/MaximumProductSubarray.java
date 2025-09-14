package star.leetcode.old.cn;

class MaximumProductSubarray{
    //2025-05-31 16:33:59
    //乘积最大子数组
    //编号：[152]
    
    public static void main(String[] args) {
        Solution solution = new MaximumProductSubarray().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxProduct(int[] nums) {
        int maxValue = Integer.MIN_VALUE;
        int[] dpMin = new int[nums.length];
        int[] dpMax = new int[nums.length];
        dpMax[0] = dpMin[0] = nums[0];
        for (int i = 1; i < nums.length; i++){
            dpMax[i] = Math.max(Math.max(nums[i], dpMax[i-1] * nums[i]), dpMin[i-1] * nums[i]);
            dpMin[i] = Math.min(Math.min(nums[i], dpMax[i-1] * nums[i]), dpMin[i-1] * nums[i]);
        }
        for (int i = 0; i < nums.length; i++){
            maxValue = Math.max(maxValue, dpMax[i]);
        }
        return maxValue;
    }


}
//leetcode submit region end(Prohibit modification and deletion)

}