package star.leetcode.old.cn;

import java.util.Arrays;

class CountTheNumberOfFairPairs{
    //2025-06-11 15:45:10
    //统计公平数对的数目
    //编号：[2563]
    
    public static void main(String[] args) {
        Solution solution = new CountTheNumberOfFairPairs().new Solution();
        // TO TEST
        // 输入：nums = [0,1,7,4,4,5], lower = 3, upper = 6 输出：6 解释：共计 6 个公平数对：(0,3)、(0,4)、(0,5)、(1,3)、(1,4) 和 (1,5) 。
        System.out.println(solution.countFairPairs(new int[]{0,0,0,0,0,0}, -1000000000, 1000000000));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        long ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int left = lowBound(nums, i+1, lower - nums[i]);
            int right = lowBound(nums, i+1, upper - nums[i] + 1) - 1;
            ans += right - left + 1;
        }
        return ans;
    }
    @SuppressWarnings("all")
    public int lowBound(int[] nums, int i, int target){
        int left = i-1;
        int right = nums.length;
        while (left + 1 < right){
            int mid = left + (right - left) / 2;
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