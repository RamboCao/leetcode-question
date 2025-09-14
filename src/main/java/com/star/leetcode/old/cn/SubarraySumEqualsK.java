package star.leetcode.old.cn;

import com.sun.source.tree.AssertTree;

import java.util.HashMap;
import java.util.Map;

class SubarraySumEqualsK{
    //2025-06-03 22:51:52
    //和为 K 的子数组
    //编号：[560]
    
    public static void main(String[] args) {
        Solution solution = new SubarraySumEqualsK().new Solution();
        // TO TEST
        System.out.println(solution.subarraySum(new int[]{1, 1, 1}, 2));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int subarraySum(int[] nums, int k) {
       Map<Integer, Integer> cnt = new HashMap<>();
       cnt.put(0, 1);
       int preSum = 0;
       int ans = 0;
        for (int x : nums) {
            preSum += x;
            if (cnt.containsKey(preSum - k)) {
                ans += cnt.get(preSum - k);
            }
            cnt.put(preSum, cnt.getOrDefault(preSum, 0) + 1);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}