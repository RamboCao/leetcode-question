package star.leetcode.old.cn;

class SubarrayProductLessThanK{
    //2025-05-22 20:58:47
    //乘积小于 K 的子数组
    //编号：[713]
    
    public static void main(String[] args) {
        Solution solution = new SubarrayProductLessThanK().new Solution();
        // TO TEST
        solution.numSubarrayProductLessThanK(new int[]{10,5,2,6}, 100);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int res = 0;
        if (k <= 1){
            return 0;
        }
        int multi = 1;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            multi *= nums[right];
            while (multi >= k) {
                multi /= nums[left];
                left += 1;
            }
            res += right - left + 1;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}