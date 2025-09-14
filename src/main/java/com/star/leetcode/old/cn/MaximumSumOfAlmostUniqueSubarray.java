package star.leetcode.old.cn;

import java.util.*;

class MaximumSumOfAlmostUniqueSubarray{
    //2025-06-06 17:33:42
    //几乎唯一子数组的最大和
    //编号：[2841]
    
    public static void main(String[] args) {
        Solution solution = new MaximumSumOfAlmostUniqueSubarray().new Solution();
        // TO TEST
        solution.maxSum(List.of(1,1,1,3), 2, 2);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {
        Map<Integer, Integer> cache = new HashMap();
        long sum = 0;
        long maxSum = 0;
        for (int i = 0; i < nums.size(); i++) {
            sum += nums.get(i);
            cache.put(nums.get(i), cache.getOrDefault(nums.get(i), 0) + 1);
            if (i < k - 1){
                continue;
            }
            if (cache.size() >= m){
                maxSum = Math.max(maxSum, sum);
            }
            int out = nums.get(i - k + 1);
            cache.put(out, cache.get(out) - 1);
            if (cache.get(out) == 0){
                cache.remove(out);
            }
            sum -= nums.get(i - k + 1);
        }
        return maxSum;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}