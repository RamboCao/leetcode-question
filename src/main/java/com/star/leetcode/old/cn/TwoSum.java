package star.leetcode.old.cn;

import java.util.HashMap;

class TwoSum{
    //2025-05-22 15:26:27
    //两数之和
    //编号：[1]
    
    public static void main(String[] args) {
        Solution solution = new TwoSum().new Solution();
        solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        // TO TEST
    }
    // map  -> key == nums[i], value = i
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])){
                return new int[]{i, map.get(target - nums[i])};
            }else {
                map.put(nums[i], i);
            }
        }
        return new int[0];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}