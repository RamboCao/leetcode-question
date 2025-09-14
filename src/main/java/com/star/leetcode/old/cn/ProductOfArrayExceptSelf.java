package star.leetcode.old.cn;

class ProductOfArrayExceptSelf{
    //2025-06-02 22:26:07
    //除自身以外数组的乘积
    //编号：[238]
    
    public static void main(String[] args) {
        Solution solution = new ProductOfArrayExceptSelf().new Solution();
        // TO TEST
        int[] nums = new int[]{1,2,3,4};
        solution.productExceptSelf(nums);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] productExceptSelf(int[] nums) {
        // 左边 i 右边
        // 左边 * 右边
        int[] left = new int[nums.length];
        left[0] = 1;
        int[] right = new int[nums.length];
        right[nums.length-1] = 1;
        for (int i = 1; i < nums.length; i++) {
            // [1, 1, 2, 6]
            left[i] = left[i-1] * nums[i-1];
        }
        for (int i = nums.length-2; i>=0; i--){
            //[24, 12, 4, 1]
            right[i] = right[i+1] * nums[i+1];
        }
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++){
            result[i] = left[i] * right[i];
        }
        return result;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}