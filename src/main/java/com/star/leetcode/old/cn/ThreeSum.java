package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class ThreeSum{
    //2025-05-24 15:30:02
    //三数之和
    //编号：[15]
    
    public static void main(String[] args) {
        Solution solution = new ThreeSum().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums.length <= 2){
            return res;
        }
        // [-4, -1, -1, 0, 1, 2]
        Arrays.sort(nums);
        for(int i = 0; i < nums.length - 2; i++){
            if (nums[i] > 0){
                break;
            }
            if (i > 0 && nums[i-1] == nums[i]){
                continue;
            }

            int target = -nums[i];
            int left = i + 1;
            int right = nums.length - 1;

            while(left < right) {
                int sum = nums[left] + nums[right];
                if (sum == target) {
                    res.add(List.of(nums[i], nums[left], nums[right]));
                    right--;
                    while (right > left && nums[right] == nums[right+1]){
                        right--;
                    }
                    left++;
                    while (left < right && nums[left] == nums[left-1]){
                        left++;
                    }
                }else if (sum > target){
                    right--;
                }else {
                    left++;
                }
            }
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}