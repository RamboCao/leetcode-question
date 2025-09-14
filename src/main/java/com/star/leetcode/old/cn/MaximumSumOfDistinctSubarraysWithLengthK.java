package star.leetcode.old.cn;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class MaximumSumOfDistinctSubarraysWithLengthK{
    //2025-06-06 20:27:48
    //长度为 K 子数组中的最大和
    //编号：[2461]
    
    public static void main(String[] args) {
        Solution solution = new MaximumSumOfDistinctSubarraysWithLengthK().new Solution();
        // TO TEST
        solution.maximumSubarraySum(new int[]{9,9,9,1,2,3}, 3);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> cache = new HashMap<>();
        long sum = 0;
        long maxSum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            cache.put(nums[i], cache.getOrDefault(nums[i], 0) + 1);
            if (i < k-1){
                continue;
            }

            if (cache.size() == k){
                maxSum = Math.max(sum, maxSum);
            }
            int out = nums[i-k+1];
            cache.put(out, cache.get(out) - 1);
            if (cache.get(out) == 0){
                cache.remove(out);
            }
            sum -= out;
        }
        return maxSum;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}