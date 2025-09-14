package star.leetcode.old.cn;

class MinimumSizeSubarraySum{
    //2025-05-22 20:44:43
    //长度最小的子数组
    //编号：[209]
    
    public static void main(String[] args) {
        Solution solution = new MinimumSizeSubarraySum().new Solution();
        // TO TEST
        solution.minSubArrayLen(7, new int[]{2,3,1,2,4,3});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        // 遇到这种窗口不重复数字，或者接近 target 连续子数组长度, 枚举右端点, 删除左端点
        int res = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                res = Math.min(res, right - left + 1);
                sum -= nums[left];
                left += 1;
            }

        }
        return res == Integer.MAX_VALUE ? 0 : res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}