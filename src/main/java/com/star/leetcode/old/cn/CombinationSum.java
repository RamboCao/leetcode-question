package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class CombinationSum{
    //2025-05-25 14:05:41
    //组合总和
    //编号：[39]
    
    public static void main(String[] args) {
        Solution solution = new CombinationSum().new Solution();
        // TO TEST
        System.out.println(solution.combinationSum(new int[]{2, 3, 6, 7}, 7));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        private List<List<Integer>> res = new ArrayList<>();

        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            combinationSumCore(candidates, 0, target, new ArrayList<>());
            return res;
        }

        public void combinationSumCore(int[] candidates, int start, int target, List<Integer> temp) {
            if (target == 0) {
                res.add(new ArrayList<>(temp));
                return;
            }

            if (target < 0){
                return;
            }

            for (int i = start; i < candidates.length; i++) {
                temp.add(candidates[i]);
                combinationSumCore(candidates, i,target - candidates[i], temp);
                temp.remove(temp.size() - 1);
            }
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}