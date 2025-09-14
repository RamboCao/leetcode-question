package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class OneFGaJU{
    //2025-05-22 22:56:43
    //三数之和
    //编号：[LCR 007]
    
    public static void main(String[] args) {
        Solution solution = new OneFGaJU().new Solution();
        // TO TEST
        solution.threeSum(new int[]{-1,0,1,2,-1,-4});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {

            if(i > 0 && nums[i-1] == nums[i]){
                continue;
            }
            int left = i + 1;
            int target = -nums[i];
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[left] + nums[right];
                if (sum == target){
                    List<Integer> temp = List.of(nums[i], nums[left], nums[right]);
                    res.add(temp);
                    left++;
                    while (left < right && nums[left-1] == nums[left]){
                        left++;
                    }
                    right--;
                    while (left < right && nums[right+1] == nums[right]){
                        right--;
                    }
                }else if(sum > target){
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