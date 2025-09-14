package star.leetcode.old.cn;

class MaximumAverageSubarrayI{
    //2025-06-06 14:12:53
    //子数组最大平均数 I
    //编号：[643]
    
    public static void main(String[] args) {
        Solution solution = new MaximumAverageSubarrayI().new Solution();
        // TO TEST
        System.out.println(solution.findMaxAverage(new int[]{-1}, 1));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxAvg = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (i < k-1){
                continue;
            }
            maxAvg = Math.max(maxAvg, sum / (double) k);
            sum -= nums[i-k+1];
        }
        return maxAvg;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}