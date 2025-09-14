package star.leetcode.old.cn;

import java.util.HashMap;
import java.util.Map;

class CountTheNumberOfGoodSubarrays {
    //2025-06-09 11:09:33
    //统计好子数组的数目
    //编号：[2537]

    public static void main(String[] args) {
        Solution solution = new CountTheNumberOfGoodSubarrays().new Solution();
        // TO
        solution.countGood(new int[]{3,1,4,3,2,2,4}, 2);
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public long countGood(int[] nums, int k) {
            int n = nums.length;
            int left = 0;
            long ans = 0;
            int pairs = 0;
            Map<Integer, Integer> cnt = new HashMap<>();
            for (int right = 0; right < n; right++) {
                int in = nums[right];
                int c = cnt.getOrDefault(in, 0);
                pairs += c;
                cnt.put(in, c+1);
                while (pairs >= k) {
                    ans += n - right;
                    int out = nums[left];
                    int o = cnt.get(out) - 1;
                    pairs -= o;
                    cnt.put(out, o);
                    left++;
                }
            }
            return ans;
        }


    }
//leetcode submit region end(Prohibit modification and deletion)

}