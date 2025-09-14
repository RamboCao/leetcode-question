package star.leetcode.old.cn;

class MinimumSizeSubarrayInInfiniteArray{
    //2025-06-08 21:48:19
    //无限数组的最短子数组
    //编号：[2875]
    
    public static void main(String[] args) {
        Solution solution = new MinimumSizeSubarrayInInfiniteArray().new Solution();
        // TO TEST
        System.out.println(solution.minSizeSubarray(new int[]{1,1,1,2,3}, 4));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int minSizeSubarray(int[] nums, int target) {
        int len = nums.length;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int count = target / sum;
        int remain= target % sum;
        int tempSum = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        for (int right = 0; right < len * 2; right++) {
            tempSum += nums[right%len];
            while (tempSum > remain){
                int out = nums[left%len];
                tempSum -= out;
                left++;
            }
            if (tempSum == remain){
                minLen = Math.min(minLen, right - left + 1);
            }
        }
        if (minLen == Integer.MAX_VALUE){
            return -1;
        }

        return count * len + minLen;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}