package star.leetcode.old.cn;

class MaximumCountOfPositiveIntegerAndNegativeInteger{
    //2025-06-10 15:41:06
    //正整数和负整数的最大计数
    //编号：[2529]
    
    public static void main(String[] args) {
        Solution solution = new MaximumCountOfPositiveIntegerAndNegativeInteger().new Solution();
        // TO TEST
        solution.maximumCount(new int[]{-3,-2,-1,0,0,1,2});

    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maximumCount(int[] nums) {
        int left = lowBound(nums, 0);
        int right = lowBound(nums, 1);
        return Math.max(left, nums.length - right);
    }
    // 返回第一个大于等于 target 的数的下标
    public int lowBound(int[] nums, int target){
        int left = -1;
        int right = nums.length;
        while (left + 1 < right){
            int mid = (right - left) / 2 + left;
            if (nums[mid] >= target){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}