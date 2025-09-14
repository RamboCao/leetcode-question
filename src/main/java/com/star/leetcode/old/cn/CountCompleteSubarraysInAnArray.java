package star.leetcode.old.cn;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class CountCompleteSubarraysInAnArray{
    //2025-06-09 10:54:04
    //统计完全子数组的数目
    //编号：[2799]
    
    public static void main(String[] args) {
        Solution solution = new CountCompleteSubarraysInAnArray().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int countCompleteSubarrays(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int len = nums.length;
        int left = 0;
        int ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int right = 0; right < len; right++) {
            int num = nums[right];
            map.put(num, map.getOrDefault(num, 0) + 1);
            while (map.size() == set.size()){
                ans += len - right;
                int out = nums[left];
                map.put(out, map.get(out) - 1);
                if (map.get(out) == 0){
                    map.remove(out);
                }
                left++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}