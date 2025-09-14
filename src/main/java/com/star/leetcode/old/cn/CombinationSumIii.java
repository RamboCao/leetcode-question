package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class CombinationSumIii{
    //2025-07-01 21:40:58
    //组合总和 III
    //编号：[216]
    
    public static void main(String[] args) {
        Solution solution = new CombinationSumIii().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        dfs(9, n, k, ans, path);
        return ans;
    }

    private void dfs(int i, int t, int k, List<List<Integer>> ans, List<Integer> path){
        int d = k - path.size();
        int sum = (i + i -d + 1) * d / 2;
        if (t < 0 || sum < t){
            return;
        }
        if (d == 0){
            ans.add(new ArrayList<>(path));
            return;
        }

        for(int j = i; j >= d; j--){
            path.add(j);
            dfs(j-1, t-j, k, ans, path);
            path.remove(path.size()-1);
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}