package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class Combinations{
    //2025-07-01 21:24:13
    //组合
    //编号：[77]
    
    public static void main(String[] args) {
        Solution solution = new Combinations().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        private List<Integer> path = new ArrayList<>();
        private List<List<Integer>> ans = new ArrayList<>();
        private int n;
        private int k;
    public List<List<Integer>> combine(int n, int k) {
        this.k = k;
        this.n = n;
        dfs(n);
        return ans;
    }

    public void dfs(int i){
        if (path.size() == k){
            ans.add(new ArrayList<>(path));
            return;
        }
        int d = k - path.size();
        if (i < d){
            return;
        }
        for(int j = i; j > 0; j--){
            path.add(j);
            dfs(j-1);
            path.remove(path.size()-1);
        }

    }
}
//leetcode submit region end(Prohibit modification and deletion)

}