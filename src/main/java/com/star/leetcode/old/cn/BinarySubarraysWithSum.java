package star.leetcode.old.cn;

import java.util.HashMap;
import java.util.Map;

class BinarySubarraysWithSum{
    //2025-06-09 17:25:54
    //和相同的二元子数组
    //编号：[930]
    
    public static void main(String[] args) {
        Solution solution = new BinarySubarraysWithSum().new Solution();
        // TO TEST
        solution.numSubarraysWithSum(new int[]{0,0,0,0,0}, 0);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        public int numSubarraysWithSum(int[] nums, int goal) {
            // >= k >=k+1
            // 前者减去后者就是 =k 的数据
            int res = numSubarraysWithSumCore(nums, goal) - numSubarraysWithSumCore(nums, goal+1);
            return Math.max(res, 0);
        }

        public int numSubarraysWithSumCore(int[] nums, int goal){
            int left = 0;
            int sum = 0;
            int ans = 0;
            int n = nums.length;
            for(int right = 0; right < n; right++){
                sum += nums[right];
                while(sum >= goal && left <= right){
                    ans += n - right;
                    if (nums[left] == 1){
                        int out = nums[left];
                        sum -= out;
                    }
                    left++;
                }
            }
            return ans;
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}