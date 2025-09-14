package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class Permutations{
    //2025-05-24 16:50:18
    //全排列
    //编号：[46]
    
    public static void main(String[] args) {
        Solution solution = new Permutations().new Solution();
        // TO TEST
        System.out.println(solution.permute(new int[]{1, 2, 3}));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        private List<List<Integer>> res = new ArrayList<>();
        public List<List<Integer>> permute(int[] nums) {
            boolean[] used = new boolean[nums.length];
            permuteCore(nums, used, new ArrayList<>());
            return res;
        }

        public void permuteCore(int[] nums, boolean[] used, List<Integer> temp){
            if (temp.size() == nums.length){
                res.add(new ArrayList<>(temp));
                return;
            }

            for(int i = 0; i < nums.length; i++){
                if (used[i]){
                    continue;
                }
                temp.add(nums[i]);
                used[i] = true;
                permuteCore(nums, used, temp);
                temp.remove(temp.size() - 1);
                used[i] = false;
            }
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}