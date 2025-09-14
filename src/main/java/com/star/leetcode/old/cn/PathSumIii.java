package star.leetcode.old.cn;

import java.util.HashMap;
import java.util.Map;

class PathSumIii{
    //2025-07-03 11:23:11
    //路径总和 III
    //编号：[437]
    
    public static void main(String[] args) {
        Solution solution = new PathSumIii().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 */

public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    private Map<Long, Integer> cnt = new HashMap<>();
    private int ans = 0;
    public int pathSum(TreeNode root, int targetSum) {
        cnt.put(0L, 1);
        long preSum = 0;
        dfs(root, preSum, targetSum);
        return ans;
    }

    public void dfs(TreeNode root, long preSum, long targetSum){
        if (root == null){
            return;
        }

        preSum += root.val;
        ans += cnt.getOrDefault(preSum - targetSum, 0);
        cnt.put(preSum, cnt.getOrDefault(preSum, 0) + 1);
        dfs(root.left, preSum, targetSum);
        dfs(root.right, preSum, targetSum);
        cnt.put(preSum, cnt.get(preSum) - 1);

    }
}
//leetcode submit region end(Prohibit modification and deletion)

}