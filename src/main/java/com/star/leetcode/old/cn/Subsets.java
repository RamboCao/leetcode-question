package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class Subsets{
    //2025-05-26 09:17:48
    //子集
    //编号：[78]
    
    public static void main(String[] args) {
        Solution solution = new Subsets().new Solution();
        // TO TEST
        // 输入：nums = [1,2,3] 输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        private List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        if (nums.length == 0){
            return res;
        }
        subsetsCore(nums, 0, new ArrayList<>());
        return res;
    }

    public void subsetsCore(int[] nums, int index, List<Integer> temp){
        res.add(new ArrayList<>(temp));
        for (int i = index; i < nums.length; i++) {
            temp.add(nums[i]);
            subsetsCore(nums, i+1, temp);
            temp.remove(temp.size() - 1);
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}