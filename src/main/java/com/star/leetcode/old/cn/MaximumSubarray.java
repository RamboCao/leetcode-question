package star.leetcode.old.cn;

class MaximumSubarray{
    //2025-05-25 15:24:59
    //最大子数组和
    //编号：[53]
    
    public static void main(String[] args) {
        Solution solution = new MaximumSubarray().new Solution();
        // TO TEST
        System.out.println(1/2d);
        solution.maxSubArray(new int[]{1,2});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int num : nums) {
            if (sum > 0){
                sum += num;
            }else {
                sum = num;
            }
            max = Math.max(sum, max);
        }
        return max;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}