package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class FindAllNumbersDisappearedInAnArray{
    //2025-06-04 13:25:38
    //找到所有数组中消失的数字
    //编号：[448]
    
    public static void main(String[] args) {
        Solution solution = new FindAllNumbersDisappearedInAnArray().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        for (int num : nums){
            // 取下标记
            int x = (num-1) % n;
            if (nums[x] <= n){
                nums[x] += n;
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++){
            if (nums[i] <= n){
                result.add(i+1);
            }
        }
        return result;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}